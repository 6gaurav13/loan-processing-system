package com.loan.repository;

import com.loan.entity.LoanApplication;
import com.loan.enums.LoanStatus;
import com.loan.enums.LoanType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface LoanApplicationRepository extends JpaRepository<LoanApplication, UUID> {

    Optional<LoanApplication> findByApplicationId(String applicationId);

    List<LoanApplication> findByLoanType(LoanType loanType);

    List<LoanApplication> findByStatus(LoanStatus status);
}
