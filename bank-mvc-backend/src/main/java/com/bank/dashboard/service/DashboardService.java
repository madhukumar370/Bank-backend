package com.bank.dashboard.service;

import com.bank.account.entity.Account;
import com.bank.account.service.AccountService;
import com.bank.dashboard.dto.AccountSummary;
import com.bank.dashboard.dto.DashboardResponse;
import com.bank.dashboard.dto.TransactionSummary;
import com.bank.transaction.entity.Transaction;
import com.bank.transaction.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.List;

@Service
public class DashboardService {

    @Autowired
    private AccountService accountService;

    @Autowired
    private TransactionService transactionService;

    public DashboardResponse getDashboardData(Long userId) {
        DashboardResponse response = new DashboardResponse();
        
        // Get user accounts
        List<Account> accounts = accountService.getUserAccounts(userId);
        response.setTotalAccounts(accounts.size());
        
        // Calculate total balance
        BigDecimal totalBalance = accounts.stream()
                .map(Account::getBalance)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        response.setTotalBalance(totalBalance);
        
        // Get recent transactions count (simplified)
        if (!accounts.isEmpty()) {
            List<Transaction> transactions = transactionService.getAccountTransactions(accounts.get(0).getId());
            response.setRecentTransactions(Math.min(transactions.size(), 5));
        }
        
        return response;
    }
}