package com.sm.SubscriptionRevenueApplication.Services;

import com.sm.SubscriptionRevenueApplication.Entities.UserSubscription;
import com.sm.SubscriptionRevenueApplication.Repositories.SubscriptionRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Component
public class SubscriptionScheduler {

    private final SubscriptionRepository subscriptionRepository;
    private final NotificationService notificationService;

    public SubscriptionScheduler(SubscriptionRepository subscriptionRepository, NotificationService notificationService) {
        this.subscriptionRepository = subscriptionRepository;
        this.notificationService = notificationService;
    }

    @Scheduled(cron = "0 0 9 * * *")
    public void sendExpiryReminder() {

        LocalDate today = LocalDate.now();

        List<LocalDate> expiryDates = List.of(
                today.plusDays(3),
                today.plusDays(2),
                today.plusDays(1)
        );

        List<UserSubscription> subscriptions =
                subscriptionRepository.findByStatusAndEndDateIn("ACTIVE", expiryDates);

        for (UserSubscription sub : subscriptions) {

            long daysLeft = ChronoUnit.DAYS.between(today, sub.getEndDate());

            notificationService.send(
                    sub.getUserId(),
                    "Your subscription will expire in " + daysLeft + " days. Please renew."
            );
        }
    }

    @Scheduled(cron = "0 5 0 * * *")
    public void expireOldSubscriptions() {

        List<UserSubscription> subscriptions =
                subscriptionRepository.findByStatusAndEndDateBefore(
                        "ACTIVE",
                        LocalDate.now()
                );

        for (UserSubscription sub : subscriptions) {
            sub.setStatus("EXPIRED");
        }

        subscriptionRepository.saveAll(subscriptions);
    }
}