package com.bank.transaction.controller;

import com.bank.config.JwtUtil;
import com.bank.transaction.dto.TransactionRequest;
import com.bank.transaction.dto.TransactionDto;
import com.bank.transaction.entity.Transaction;
import com.bank.transaction.service.TransactionService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@CrossOrigin(origins = {"http://localhost:4200", "http://localhost:4201"})
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/deposit/{accountId}")
    public ResponseEntity<TransactionDto> deposit(@PathVariable Long accountId,
                                             @Valid @RequestBody TransactionRequest request) {
        Transaction transaction = transactionService.deposit(accountId, request.getAmount(), request.getDescription());
        return ResponseEntity.ok(convertToDto(transaction));
    }

    @PostMapping("/withdraw/{accountId}")
    public ResponseEntity<?> withdraw(@PathVariable Long accountId,
                                              @Valid @RequestBody TransactionRequest request) {
        try {
            Transaction transaction = transactionService.withdraw(accountId, request.getAmount(), request.getDescription());
            return ResponseEntity.ok(convertToDto(transaction));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/transfer/{fromAccountId}")
    public ResponseEntity<?> transfer(@PathVariable Long fromAccountId,
                                              @Valid @RequestBody TransactionRequest request) {
        try {
            // Validate toAccountNumber is provided
            if (request.getToAccountNumber() == null || request.getToAccountNumber().trim().isEmpty()) {
                return ResponseEntity.badRequest().body("Recipient account number is required");
            }
            
            Transaction transaction = transactionService.transfer(fromAccountId, request.getToAccountNumber().trim(), 
                                                                request.getAmount(), request.getDescription());
            return ResponseEntity.ok(convertToDto(transaction));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/account/{accountId}")
    public ResponseEntity<List<TransactionDto>> getAccountTransactions(@PathVariable Long accountId) {
        List<Transaction> transactions = transactionService.getAccountTransactions(accountId);
        List<TransactionDto> transactionDtos = transactions.stream().map(this::convertToDto).toList();
        return ResponseEntity.ok(transactionDtos);
    }

    private TransactionDto convertToDto(Transaction transaction) {
        TransactionDto dto = new TransactionDto();
        dto.setId(transaction.getId());
        dto.setTransactionType(transaction.getTransactionType().toString());
        dto.setAmount(transaction.getAmount());
        dto.setDescription(transaction.getDescription());
        dto.setFromAccountId(transaction.getFromAccount() != null ? transaction.getFromAccount().getId() : null);
        dto.setToAccountId(transaction.getToAccount() != null ? transaction.getToAccount().getId() : null);
        dto.setTransactionDate(transaction.getTransactionDate());
        dto.setStatus(transaction.getStatus().toString());
        return dto;
    }
}