package com.sm.SubscriptionRevenueApplication.Services;

import com.sm.SubscriptionRevenueApplication.Entities.ContentPost;
import com.sm.SubscriptionRevenueApplication.Repositories.ContentRepository;
import com.sm.SubscriptionRevenueApplication.Repositories.SubscriptionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class ContentService {

    private final ContentRepository contentRepository;
    private final SubscriptionRepository subscriptionRepository;

    public ContentService(ContentRepository contentRepository, SubscriptionRepository subscriptionRepository) {
        this.contentRepository = contentRepository;
        this.subscriptionRepository = subscriptionRepository;
    }

    public ContentPost createContent(ContentPost content) {
        return contentRepository.save(content);
    }

    public ContentPost getContent(Long contentId, Long userId) {

        ContentPost content = contentRepository.findById(contentId)
                .orElseThrow(() -> new RuntimeException("Content not found"));

        if (content.isPaid()) {

            boolean active = subscriptionRepository
                    .existsByUserIdAndStatusAndEndDateAfter(
                            userId,
                            "ACTIVE",
                            LocalDate.now()
                    );

            if (!active) {
                throw new RuntimeException("Please subscribe to view this paid content");
            }
        }

        return content;
    }
}