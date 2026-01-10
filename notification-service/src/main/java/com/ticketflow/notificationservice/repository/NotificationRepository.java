package com.ticketflow.notificationservice.repository;

import com.ticketflow.notificationservice.model.Notification;
import com.ticketflow.notificationservice.model.NotificationStatus;
import com.ticketflow.notificationservice.model.NotificationType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByUserId(Long userId);

    List<Notification> findByStatus(NotificationStatus status);

    List<Notification> findByType(NotificationType type);

    List<Notification> findBySentAtBetween(LocalDateTime start, LocalDateTime end);

    List<Notification> findByUserIdAndStatus(Long userId, NotificationStatus status);
}

