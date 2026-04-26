package com.sm.SubscriptionRevenueApplication.Controllers;

import com.sm.SubscriptionRevenueApplication.Entities.ContentPost;
import com.sm.SubscriptionRevenueApplication.Services.ContentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/content")
public class ContentController {

    private final ContentService contentService;

    public ContentController(ContentService contentService) {
        this.contentService = contentService;
    }

    @PostMapping
    public ResponseEntity<ContentPost> createContent(
            @RequestBody ContentPost content) {

        return ResponseEntity.ok(contentService.createContent(content));
    }

    @GetMapping("/{contentId}")
    public ResponseEntity<ContentPost> getContent(
            @PathVariable Long contentId,
            @RequestParam Long userId) {

        return ResponseEntity.ok(
                contentService.getContent(contentId, userId)
        );
    }
}
