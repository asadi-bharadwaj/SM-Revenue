package com.sm.SubscriptionRevenueApplication.Services;

import com.sm.SubscriptionRevenueApplication.Entities.SubscriptionPlan;
import com.sm.SubscriptionRevenueApplication.Repositories.PlanRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlanService {

    private final PlanRepository planRepository;

    public PlanService(PlanRepository planRepository) {
        this.planRepository = planRepository;
    }

    public SubscriptionPlan createPlan(SubscriptionPlan plan) {
        return planRepository.save(plan);
    }

    public List<SubscriptionPlan> getAllPlans() {
        return planRepository.findAll();
    }
}