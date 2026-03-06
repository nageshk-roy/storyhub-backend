package com.nagesh.storyhub.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nagesh.storyhub.model.Notification;
import com.nagesh.storyhub.model.UserModel;
@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findByReceiverOrderByCreatedAtDesc(UserModel receiver);

}