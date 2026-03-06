package com.nagesh.storyhub.service;


import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.nagesh.storyhub.model.Notification;
import com.nagesh.storyhub.model.UserModel;
import com.nagesh.storyhub.repository.NotificationRepository;
import com.nagesh.storyhub.repository.UserRepository;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    public NotificationService(NotificationRepository notificationRepository,
                               UserRepository userRepository) {
        this.notificationRepository = notificationRepository;
        this.userRepository = userRepository;
    }

    public void createNotification(UserModel receiver, String message) {

        Notification notification = new Notification(message, receiver);

        notificationRepository.save(notification);
    }

    public List<Notification> getUserNotifications() {

        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();

        UserModel user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return notificationRepository.findByReceiverOrderByCreatedAtDesc(user);
    }

    public void markAsRead(Long notificationId) {

        Notification notification = notificationRepository.findById(notificationId)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        notification.setReadStatus(true);

        notificationRepository.save(notification);
    }
}