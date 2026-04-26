package com.sm.SubscriptionRevenueApplication.Services;

import com.sm.SubscriptionRevenueApplication.Entities.Payment;
import com.sm.SubscriptionRevenueApplication.Entities.SubscriptionPlan;
import com.sm.SubscriptionRevenueApplication.Entities.UserSubscription;
import com.sm.SubscriptionRevenueApplication.Repositories.PaymentRepository;
import com.sm.SubscriptionRevenueApplication.Repositories.PlanRepository;
import com.sm.SubscriptionRevenueApplication.Repositories.SubscriptionRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;

@Service
public class SubscriptionService {

    private final PaymentRepository paymentRepository;
    private final PlanRepository planRepository;
    private final SubscriptionRepository subscriptionRepository;

    public SubscriptionService(PaymentRepository paymentRepository, PlanRepository planRepository, SubscriptionRepository subscriptionRepository) {
        this.paymentRepository = paymentRepository;
        this.planRepository = planRepository;
        this.subscriptionRepository = subscriptionRepository;
    }

    public Payment createPayment(Long userId, Long planId) {

        SubscriptionPlan plan = planRepository.findById(planId)
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        Payment payment = new Payment();
        payment.setUserId(userId);
        payment.setPlanId(planId);
        payment.setAmount(plan.getPrice());
        payment.setStatus("CREATED");

        return paymentRepository.save(payment);
    }

    public UserSubscription paymentSuccess(Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setStatus("SUCCESS");
        paymentRepository.save(payment);

        SubscriptionPlan plan = planRepository.findById(payment.getPlanId())
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        UserSubscription sub = new UserSubscription();
        sub.setUserId(payment.getUserId());
        sub.setPlanId(payment.getPlanId());
        sub.setPaymentId(payment.getId());
        sub.setStartDate(LocalDate.now());
        sub.setEndDate(LocalDate.now().plusDays(plan.getDurationDays()));
        sub.setStatus("ACTIVE");

        return subscriptionRepository.save(sub);
    }

    public boolean hasActiveSubscription(Long userId) {
        return subscriptionRepository.existsByUserIdAndStatusAndEndDateAfter(
                userId,
                "ACTIVE",
                LocalDate.now()
        );
    }

    public String getSubscriptionStatus(Long userId) {

        boolean active = hasActiveSubscription(userId);

        if (active) {
            return "ACTIVE";
        }

        return "NOT ACTIVE";
    }

    public BigDecimal getTotalRevenue() {
        BigDecimal revenue = paymentRepository.getTotalRevenue();
        return revenue == null ? BigDecimal.ZERO : revenue;
    }
}
