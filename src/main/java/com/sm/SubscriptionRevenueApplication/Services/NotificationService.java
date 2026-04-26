package com.sm.SubscriptionRevenueApplication.Services;

import com.sm.SubscriptionRevenueApplication.Entities.Notification;
import com.sm.SubscriptionRevenueApplication.Repositories.NotificationRepository;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public void send(Long userId, String message) {

        Notification notification = new Notification();
        notification.setUserId(userId);
        notification.setMessage(message);
        notification.setStatus("SENT");

        notificationRepository.save(notification);

        System.out.println("Notification sent to user " + userId + ": " + message);
    }
}
