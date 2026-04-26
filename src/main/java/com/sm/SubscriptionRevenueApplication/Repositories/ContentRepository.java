package com.sm.SubscriptionRevenueApplication.Repositories;

import com.sm.SubscriptionRevenueApplication.Entities.ContentPost;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContentRepository extends JpaRepository<ContentPost, Long> {
}