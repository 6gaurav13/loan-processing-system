package com.loan.repository;

import com.loan.entity.HomeLoanLog;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface HomeLoanLogRepository extends JpaRepository<HomeLoanLog, UUID> {

    List<HomeLoanLog> findByApplicationIdOrderByCreatedAtAsc(String applicationId);
}
