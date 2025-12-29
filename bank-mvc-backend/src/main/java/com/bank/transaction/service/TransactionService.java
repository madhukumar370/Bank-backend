package com.bank.transaction.service;

import com.bank.account.entity.Account;
import com.bank.account.service.AccountService;
import com.bank.transaction.entity.Transaction;
import com.bank.transaction.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository transactionRepository;

    @Autowired
    private AccountService accountService;

    @Transactional
    public Transaction deposit(Long accountId, BigDecimal amount, String description) {
        Account account = accountService.getAccountById(accountId);
        
        Transaction transaction = new Transaction();
        transaction.setTransactionType(Transaction.TransactionType.DEPOSIT);
        transaction.setAmount(amount);
        transaction.setDescription(description);
        transaction.setToAccount(account);
        
        BigDecimal newBalance = account.getBalance().add(amount);
        accountService.updateBalance(accountId, newBalance);
        
        return transactionRepository.save(transaction);
    }

    @Transactional
    public Transaction withdraw(Long accountId, BigDecimal amount, String description) {
        Account account = accountService.getAccountById(accountId);
        
        if (account.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds");
        }
        
        Transaction transaction = new Transaction();
        transaction.setTransactionType(Transaction.TransactionType.WITHDRAWAL);
        transaction.setAmount(amount);
        transaction.setDescription(description);
        transaction.setFromAccount(account);
        
        BigDecimal newBalance = account.getBalance().subtract(amount);
        accountService.updateBalance(accountId, newBalance);
        
        return transactionRepository.save(transaction);
    }

    @Transactional
    public Transaction transfer(Long fromAccountId, String toAccountNumber, BigDecimal amount, String description) {
        Account fromAccount = accountService.getAccountById(fromAccountId);
        Account toAccount = accountService.getAccountByNumber(toAccountNumber);
        
        if (fromAccount.getBalance().compareTo(amount) < 0) {
            throw new RuntimeException("Insufficient funds");
        }
        
        Transaction transaction = new Transaction();
        transaction.setTransactionType(Transaction.TransactionType.TRANSFER);
        transaction.setAmount(amount);
        transaction.setDescription(description);
        transaction.setFromAccount(fromAccount);
        transaction.setToAccount(toAccount);
        
        BigDecimal fromNewBalance = fromAccount.getBalance().subtract(amount);
        BigDecimal toNewBalance = toAccount.getBalance().add(amount);
        
        accountService.updateBalance(fromAccountId, fromNewBalance);
        accountService.updateBalance(toAccount.getId(), toNewBalance);
        
        return transactionRepository.save(transaction);
    }

    public List<Transaction> getAccountTransactions(Long accountId) {
        return transactionRepository.findByAccountId(accountId);
    }
}