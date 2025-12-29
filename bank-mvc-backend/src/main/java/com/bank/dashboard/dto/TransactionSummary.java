package com.bank.dashboard.dto;

import java.math.BigDecimal;

public class TransactionSummary {
    private String type;
    private BigDecimal amount;
    private String description;
    private String date;

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
}