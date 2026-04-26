package com.sm.SubscriptionRevenueApplication.Controllers;

import com.sm.SubscriptionRevenueApplication.Entities.SubscriptionPlan;
import com.sm.SubscriptionRevenueApplication.Services.PlanService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/plans")
public class PlanController {

    private final PlanService planService;

    public PlanController(PlanService planService) {
        this.planService = planService;
    }

    @PostMapping
    public ResponseEntity<SubscriptionPlan> createPlan(
            @RequestBody SubscriptionPlan plan) {

        return ResponseEntity.ok(planService.createPlan(plan));
    }

    @GetMapping
    public ResponseEntity<List<SubscriptionPlan>> getAllPlans() {
        return ResponseEntity.ok(planService.getAllPlans());
    }
}
