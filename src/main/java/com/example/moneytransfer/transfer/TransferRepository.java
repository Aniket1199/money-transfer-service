package com.example.moneytransfer.transfer;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface TransferRepository extends JpaRepository<Transfer, UUID> {
	@Query("select coalesce(sum(t.amountSent), 0) from Transfer t "
			+ "where t.sourceAccountId = :sourceId and t.status = :status and t.createdAt >= :since")
	BigDecimal sumSentSince(@Param("sourceId") UUID sourceId,
            @Param("status") TransferStatus status,
            @Param("since") Instant since);
	// sent transfers (any status) + received transfers (only successful ones)
	@Query("select t from Transfer t where t.sourceAccountId = :id "
			+ "or (t.targetAccountId = :id and t.status = :ok) order by t.createdAt desc")
	List<Transfer> findHistory(@Param("id") UUID id, @Param("ok") TransferStatus ok);
}
