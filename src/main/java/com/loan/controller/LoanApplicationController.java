package com.loan.controller;

import com.loan.dto.HomeLoanLogResponse;
import com.loan.dto.LoanApplicationRequest;
import com.loan.dto.LoanApplicationResponse;
import com.loan.enums.LoanProvider;
import com.loan.enums.LoanStatus;
import com.loan.enums.LoanType;
import com.loan.service.LoanApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/loans")
public class LoanApplicationController {

    private final LoanApplicationService loanApplicationService;

    public LoanApplicationController(LoanApplicationService loanApplicationService) {
        this.loanApplicationService = loanApplicationService;
    }

    @PostMapping("/applications")
    public ResponseEntity<LoanApplicationResponse> submitApplication(
            @Valid @RequestBody LoanApplicationRequest request) {
        LoanApplicationResponse response = loanApplicationService.submitApplication(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PostMapping("/applications/{applicationId}/process")
    public ResponseEntity<LoanApplicationResponse> processApplication(
            @PathVariable String applicationId) {
        LoanApplicationResponse response = loanApplicationService.processApplication(applicationId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/applications/{applicationId}")
    public ResponseEntity<LoanApplicationResponse> getApplication(
            @PathVariable String applicationId) {
        return ResponseEntity.ok(loanApplicationService.getApplication(applicationId));
    }

    @GetMapping("/applications")
    public ResponseEntity<List<LoanApplicationResponse>> getApplications(
            @RequestParam(required = false) LoanType loanType,
            @RequestParam(required = false) LoanStatus status) {
        return ResponseEntity.ok(loanApplicationService.getApplications(loanType, status));
    }

    @GetMapping("/providers")
    public ResponseEntity<List<LoanProvider>> getProviders(@RequestParam LoanType loanType) {
        return ResponseEntity.ok(loanApplicationService.getProviders(loanType));
    }

    @GetMapping("/applications/{applicationId}/logs")
    public ResponseEntity<List<HomeLoanLogResponse>> getHomeLoanLogs(
            @PathVariable String applicationId) {
        return ResponseEntity.ok(loanApplicationService.getHomeLoanLogs(applicationId));
    }
}
