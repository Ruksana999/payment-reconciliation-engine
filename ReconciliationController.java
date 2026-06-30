package com.ruksana.reconengine;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reconcile")
public class ReconciliationController {

    private final ReconciliationService reconciliationService;

    public ReconciliationController(ReconciliationService reconciliationService) {
        this.reconciliationService = reconciliationService;
    }

    @PostMapping
    public List<ReconciliationResult> reconcile(@RequestBody ReconciliationRequest request) {
        return reconciliationService.reconcile(request.getBankRecords(), request.getInternalRecords());
    }
}