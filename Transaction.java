package com.ruksana.reconengine;

import java.math.BigDecimal;

public class Transaction {
    private String transactionId;
    private BigDecimal amount;
    private String status;

    public Transaction() {}

    public Transaction(String transactionId, BigDecimal amount, String status) {
        this.transactionId = transactionId;
        this.amount = amount;
        this.status = status;
    }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}