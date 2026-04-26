package com.sm.SubscriptionRevenueApplication.Repositories;

import com.sm.SubscriptionRevenueApplication.Entities.UserSubscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface SubscriptionRepository extends JpaRepository<UserSubscription, Long> {

    boolean existsByUserIdAndStatusAndEndDateAfter(
            Long userId,
            String status,
            LocalDate date
    );

    List<UserSubscription> findByStatusAndEndDateIn(
            String status,
            List<LocalDate> endDates
    );

    List<UserSubscription> findByStatusAndEndDateBefore(
            String status,
            LocalDate date
    );

    Optional<UserSubscription> findTopByUserIdOrderByEndDateDesc(Long userId);
}
