package com.nourishlink.notification.service;

import com.nourishlink.notification.dto.NotificationDto;
import com.nourishlink.notification.dto.SendNotificationRequestDto;

import java.util.List;
import java.util.UUID;

public interface NotificationService {
    NotificationDto sendNotification(SendNotificationRequestDto request);
    List<NotificationDto> getUserNotifications(String userEmail);
    NotificationDto markAsRead(UUID id, String userEmail);
    void markAllAsRead(String userEmail);
    long getUnreadCount(String userEmail);
}
