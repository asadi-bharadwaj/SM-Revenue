package com.sm.SubscriptionRevenueApplication.Repositories;

import com.sm.SubscriptionRevenueApplication.Entities.SubscriptionPlan;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlanRepository extends JpaRepository<SubscriptionPlan, Long> {
}
