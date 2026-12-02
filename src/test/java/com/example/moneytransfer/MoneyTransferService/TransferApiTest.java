package com.example.moneytransfer.MoneyTransferService;

import java.math.BigDecimal;
import java.util.UUID;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.http.MediaType;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.jackson.autoconfigure.JacksonProperties.Json;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;

import com.example.moneytransfer.MoneyTransferServiceApplication;
import com.example.moneytransfer.transfer.exchange.ExchangeRateClient;
import tools.jackson.databind.ObjectMapper;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@SpringBootTest(classes = MoneyTransferServiceApplication.class)
@AutoConfigureMockMvc
public class TransferApiTest {
	@Autowired
	MockMvc mvc;
	@Autowired
	ObjectMapper json;
	@MockitoBean
	ExchangeRateClient exchange;

	@BeforeEach
	void stubRate() {
		when(exchange.getRate(any(), any())).thenReturn(new BigDecimal("1.10"));
	}


	@Test
	void crossCurrencyTransferConvertsAmount() throws Exception {
		UUID anna = account("EUR", "1000"), ben = account("USD", "0");
		transfer(anna, ben, "100").andExpect(status().isCreated()).andExpect(jsonPath("$.amountReceived").value(110.0))
				.andExpect(jsonPath("$.exchangeRate").value(1.10)).andExpect(jsonPath("$.status").value("SUCCESS"));
		mvc.perform(get("/api/accounts/" + anna)).andExpect(jsonPath("$.balance").value(900.0));
		mvc.perform(get("/api/accounts/" + ben)).andExpect(jsonPath("$.balance").value(110.0));
	}

	@Test void rulesViolatedReturnsAssignmentErrorModel() throws Exception {
        UUID eur = account("EUR", "5000"), usd = account("USD", "0");
        transfer(eur, usd, "1200").andExpect(status().isUnprocessableEntity())
            .andExpect(jsonPath("$.status").value(422))
            .andExpect(jsonPath("$['trace-id']").exists())
            .andExpect(jsonPath("$.message").value("Rules violated: Single transfer limit, Cross-currency limit"));

}
    private UUID account(String currency, String openingBalance) throws Exception {
        String userJson = mvc.perform(post("/api/users")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json.writeValueAsString(java.util.Map.of(
                        "name", "Test User",
                        "email", "user-" + UUID.randomUUID() + "@example.com"))))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        String userId = json.readTree(userJson).get("id").asString();

        String accountJson = mvc.perform(post("/api/users/" + userId + "/accounts")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json.writeValueAsString(java.util.Map.of(
                        "currency", currency,
                        "openingBalance", new BigDecimal(openingBalance)))))
                .andExpect(status().isCreated())
                .andReturn().getResponse().getContentAsString();

        return UUID.fromString(json.readTree(accountJson).get("id").asString());
    }

    private ResultActions transfer(UUID sourceId, UUID targetId, String amount) throws Exception {
        return mvc.perform(post("/api/transfers")
                .contentType(MediaType.APPLICATION_JSON)
                .content(json.writeValueAsString(java.util.Map.of(
                        "sourceAccountId", sourceId,
                        "targetAccountId", targetId,
                        "amount", new BigDecimal(amount)))));
    }
}