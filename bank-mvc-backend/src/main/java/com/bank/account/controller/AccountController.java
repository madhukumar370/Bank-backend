package com.bank.account.controller;

import com.bank.account.dto.AccountDto;
import com.bank.account.dto.AccountRequest;
import com.bank.account.entity.Account;
import com.bank.account.service.AccountService;
import com.bank.config.JwtUtil;
import com.bank.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpServletRequest;
import java.util.List;

@RestController
@RequestMapping("/api/accounts")
@CrossOrigin(origins = "http://localhost:4200")
public class AccountController {

    @Autowired
    private AccountService accountService;

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    private Long getUserIdFromToken(HttpServletRequest httpRequest) {
        String token = httpRequest.getHeader("Authorization").substring(7);
        return jwtUtil.getUserIdFromToken(token);
    }

    @GetMapping
    public ResponseEntity<List<AccountDto>> getUserAccounts(HttpServletRequest httpRequest) {
        Long userId = getUserIdFromToken(httpRequest);
        List<Account> accounts = accountService.getUserAccounts(userId);
        List<AccountDto> accountDtos = accounts.stream().map(this::convertToDto).toList();
        return ResponseEntity.ok(accountDtos);
    }

    @PostMapping
    public ResponseEntity<AccountDto> createAccount(@RequestBody AccountRequest request, 
                                               HttpServletRequest httpRequest) {
        Long userId = getUserIdFromToken(httpRequest);
        Account.AccountType accountType = Account.AccountType.valueOf(request.getAccountType().toUpperCase());
        Account account = accountService.createAccount(userService.findById(userId), accountType);
        return ResponseEntity.ok(convertToDto(account));
    }

    @GetMapping("/{accountId}")
    public ResponseEntity<AccountDto> getAccount(@PathVariable Long accountId, HttpServletRequest httpRequest) {
        Long userId = getUserIdFromToken(httpRequest);
        Account account = accountService.getAccountById(accountId);
        
        if (!account.getUser().getId().equals(userId)) {
            return ResponseEntity.status(403).build();
        }
        
        return ResponseEntity.ok(convertToDto(account));
    }

    @DeleteMapping("/{accountId}")
    public ResponseEntity<?> deactivateAccount(@PathVariable Long accountId, HttpServletRequest httpRequest) {
        Long userId = getUserIdFromToken(httpRequest);
        Account account = accountService.getAccountById(accountId);
        
        if (!account.getUser().getId().equals(userId)) {
            return ResponseEntity.status(403).build();
        }
        
        accountService.deactivateAccount(accountId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/number/{accountNumber}")
    public ResponseEntity<AccountDto> getAccountByNumber(@PathVariable String accountNumber) {
        Account account = accountService.getAccountByNumber(accountNumber);
        return ResponseEntity.ok(convertToDto(account));
    }

    private AccountDto convertToDto(Account account) {
        AccountDto dto = new AccountDto();
        dto.setId(account.getId());
        dto.setAccountNumber(account.getAccountNumber());
        dto.setAccountType(account.getAccountType().toString());
        dto.setBalance(account.getBalance());
        dto.setIsActive(account.getIsActive());
        dto.setCreatedAt(account.getCreatedAt());
        dto.setUpdatedAt(account.getUpdatedAt());
        return dto;
    }
}