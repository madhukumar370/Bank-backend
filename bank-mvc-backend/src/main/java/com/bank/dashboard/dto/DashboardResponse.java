package com.bank.dashboard.dto;

import java.math.BigDecimal;
import java.util.List;

public class DashboardResponse {
    private BigDecimal totalBalance;
    private int totalAccounts;
    private int recentTransactions;
    private List<AccountSummary> accounts;
    private List<TransactionSummary> transactions;

    public BigDecimal getTotalBalance() { return totalBalance; }
    public void setTotalBalance(BigDecimal totalBalance) { this.totalBalance = totalBalance; }

    public int getTotalAccounts() { return totalAccounts; }
    public void setTotalAccounts(int totalAccounts) { this.totalAccounts = totalAccounts; }

    public int getRecentTransactions() { return recentTransactions; }
    public void setRecentTransactions(int recentTransactions) { this.recentTransactions = recentTransactions; }

    public List<AccountSummary> getAccounts() { return accounts; }
    public void setAccounts(List<AccountSummary> accounts) { this.accounts = accounts; }

    public List<TransactionSummary> getTransactions() { return transactions; }
    public void setTransactions(List<TransactionSummary> transactions) { this.transactions = transactions; }
}