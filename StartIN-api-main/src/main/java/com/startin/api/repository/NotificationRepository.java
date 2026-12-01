package com.startin.api.repository;

import com.startin.api.model.Notification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {

    List<Notification> findAllByOrderByCreatedAtDesc();

    List<Notification> findByRecipientRoleIgnoreCaseOrderByCreatedAtDesc(String recipientRole);

    List<Notification> findByTypeIgnoreCaseOrderByCreatedAtDesc(String type);
}
