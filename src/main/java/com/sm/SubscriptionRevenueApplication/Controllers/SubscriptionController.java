package com.sm.SubscriptionRevenueApplication.Controllers;

import com.sm.SubscriptionRevenueApplication.Entities.Payment;
import com.sm.SubscriptionRevenueApplication.Entities.UserSubscription;
import com.sm.SubscriptionRevenueApplication.Services.SubscriptionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @PostMapping("/create-payment")
    public ResponseEntity<Payment> createPayment(
            @RequestParam Long userId,
            @RequestParam Long planId) {

        return ResponseEntity.ok(
                subscriptionService.createPayment(userId, planId)
        );
    }

    @PostMapping("/payment-success")
    public ResponseEntity<UserSubscription> paymentSuccess(
            @RequestParam Long paymentId) {

        return ResponseEntity.ok(
                subscriptionService.paymentSuccess(paymentId)
        );
    }

    @GetMapping("/status/{userId}")
    public ResponseEntity<String> getStatus(@PathVariable Long userId) {

        return ResponseEntity.ok(
                subscriptionService.getSubscriptionStatus(userId)
        );
    }

    @GetMapping("/revenue")
    public ResponseEntity<BigDecimal> getRevenue() {
        return ResponseEntity.ok(subscriptionService.getTotalRevenue());
    }
}