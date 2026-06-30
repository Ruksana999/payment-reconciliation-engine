package com.ruksana.reconengine;

import java.util.List;

public class ReconciliationRequest {
    private List<Transaction> bankRecords;
    private List<Transaction> internalRecords;

    public List<Transaction> getBankRecords() { return bankRecords; }
    public void setBankRecords(List<Transaction> bankRecords) { this.bankRecords = bankRecords; }

    public List<Transaction> getInternalRecords() { return internalRecords; }
    public void setInternalRecords(List<Transaction> internalRecords) { this.internalRecords = internalRecords; }
}