package com.nagesh.storyhub.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.nagesh.storyhub.model.Notification;
import com.nagesh.storyhub.model.UserModel;
import com.nagesh.storyhub.repository.NotificationRepository;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    public void createNotification(UserModel user, String message) {

        Notification notification = new Notification();

        notification.setRecipient(user);
        notification.setMessage(message);
        notification.setRead(false);

        notificationRepository.save(notification);
    }

    public List<Notification> getUserNotifications(UserModel user) {

        return notificationRepository.findByRecipientOrderByIdDesc(user);

    }

    public void markAsRead(Long id) {

        Notification notification = notificationRepository
                .findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        notification.setRead(true);

        notificationRepository.save(notification);
    }
}