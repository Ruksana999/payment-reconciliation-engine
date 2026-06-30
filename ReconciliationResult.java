package com.ruksana.reconengine;

public class ReconciliationResult {
    private String transactionId;
    private String resultType; // MATCHED, MISSING_IN_INTERNAL, MISSING_IN_BANK, AMOUNT_MISMATCH
    private String details;

    public ReconciliationResult(String transactionId, String resultType, String details) {
        this.transactionId = transactionId;
        this.resultType = resultType;
        this.details = details;
    }

    public String getTransactionId() { return transactionId; }
    public String getResultType() { return resultType; }
    public String getDetails() { return details; }
}