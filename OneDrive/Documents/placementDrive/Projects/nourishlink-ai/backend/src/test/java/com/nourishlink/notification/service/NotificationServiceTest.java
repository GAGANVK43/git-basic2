package com.nourishlink.notification.service;

import com.nourishlink.notification.dto.NotificationDto;
import com.nourishlink.notification.dto.SendNotificationRequestDto;
import com.nourishlink.notification.entity.Notification;
import com.nourishlink.notification.repository.NotificationRepository;
import com.nourishlink.user.entity.User;
import com.nourishlink.user.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @Mock
    private NotificationRepository notificationRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private NotificationServiceImpl notificationService;

    private User recipient;
    private Notification notification;

    @BeforeEach
    void setUp() {
        recipient = User.builder()
                .fullName("Asha Foundation NGO")
                .email("contact@asha.org")
                .phoneNumber("+919876500000")
                .build();
        recipient.setId(UUID.randomUUID());

        notification = Notification.builder()
                .id(UUID.randomUUID())
                .user(recipient)
                .title("Surplus Food Claimed")
                .message("Your order for 20kg Biryani has been confirmed!")
                .channel("IN_APP")
                .type("ORDER_CLAIMED")
                .isRead(false)
                .build();
    }

    @Test
    @DisplayName("sendNotification - Dispatches Alert & Saves to DB")
    void sendNotification_Success() {
        SendNotificationRequestDto req = new SendNotificationRequestDto(
                recipient.getId(),
                "Surplus Food Claimed",
                "Your order for 20kg Biryani has been confirmed!",
                "IN_APP",
                "ORDER_CLAIMED"
        );

        when(userRepository.findById(recipient.getId())).thenReturn(Optional.of(recipient));
        when(notificationRepository.save(any(Notification.class))).thenReturn(notification);

        NotificationDto dto = notificationService.sendNotification(req);

        assertThat(dto).isNotNull();
        assertThat(dto.getTitle()).isEqualTo("Surplus Food Claimed");
        assertThat(dto.getIsRead()).isFalse();
        verify(notificationRepository, times(1)).save(any(Notification.class));
    }

    @Test
    @DisplayName("getUserNotifications - Returns Recipient Feed")
    void getUserNotifications_Success() {
        when(userRepository.findByEmail(recipient.getEmail())).thenReturn(Optional.of(recipient));
        when(notificationRepository.findByUserIdOrderByCreatedAtDesc(recipient.getId())).thenReturn(List.of(notification));

        List<NotificationDto> list = notificationService.getUserNotifications(recipient.getEmail());

        assertThat(list).hasSize(1);
        assertThat(list.get(0).getType()).isEqualTo("ORDER_CLAIMED");
    }
}
