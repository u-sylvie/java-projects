package com.eucl.prepaid.repository;

import com.eucl.prepaid.entity.NotificationMessage;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface NotificationMessageRepository extends JpaRepository<NotificationMessage, Long> {
    List<NotificationMessage> findBySentFalse();
}
