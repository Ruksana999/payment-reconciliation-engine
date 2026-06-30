package com.ruksana.reconengine;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ReconciliationService {

    public List<ReconciliationResult> reconcile(List<Transaction> bankRecords, List<Transaction> internalRecords) {
        List<ReconciliationResult> results = new ArrayList<>();
        Map<String, Transaction> internalMap = new HashMap<>();
        for (Transaction t : internalRecords) {
            internalMap.put(t.getTransactionId(), t);
        }

        Set<String> matchedIds = new HashSet<>();

        for (Transaction bankTxn : bankRecords) {
            Transaction internalTxn = internalMap.get(bankTxn.getTransactionId());
            if (internalTxn == null) {
                results.add(new ReconciliationResult(
                        bankTxn.getTransactionId(),
                        "MISSING_IN_INTERNAL",
                        "Present in bank statement but not found in internal records"
                ));
            } else {
                matchedIds.add(bankTxn.getTransactionId());
                if (bankTxn.getAmount().compareTo(internalTxn.getAmount()) != 0) {
                    results.add(new ReconciliationResult(
                            bankTxn.getTransactionId(),
                            "AMOUNT_MISMATCH",
                            "Bank amount: " + bankTxn.getAmount() + ", Internal amount: " + internalTxn.getAmount()
                    ));
                } else {
                    results.add(new ReconciliationResult(
                            bankTxn.getTransactionId(),
                            "MATCHED",
                            "Amounts match: " + bankTxn.getAmount()
                    ));
                }
            }
        }

        for (Transaction internalTxn : internalRecords) {
            if (!matchedIds.contains(internalTxn.getTransactionId())) {
                results.add(new ReconciliationResult(
                        internalTxn.getTransactionId(),
                        "MISSING_IN_BANK",
                        "Present in internal records but not found in bank statement"
                ));
            }
        }

        return results;
    }
}