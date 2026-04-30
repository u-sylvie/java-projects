package com.eucl.prepaid.controller;

import com.eucl.prepaid.dto.common.MessageResponse;
import com.eucl.prepaid.service.impl.NotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {
    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/dispatch")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<MessageResponse> dispatch() {
        int count = notificationService.dispatchPendingNotifications();
        return ResponseEntity.ok(new MessageResponse("Dispatched " + count + " notification(s)"));
    }
}
