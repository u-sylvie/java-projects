package com.eucl.prepaid.service.impl;

import com.eucl.prepaid.entity.NotificationMessage;
import com.eucl.prepaid.repository.NotificationMessageRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationService {

    private final JdbcTemplate jdbcTemplate;
    private final NotificationMessageRepository notificationMessageRepository;
    private final JavaMailSender mailSender;

    @Value("${spring.mail.username:}")
    private String fromAddress;

    public NotificationService(JdbcTemplate jdbcTemplate, NotificationMessageRepository notificationMessageRepository, JavaMailSender mailSender) {
        this.jdbcTemplate = jdbcTemplate;
        this.notificationMessageRepository = notificationMessageRepository;
        this.mailSender = mailSender;
    }

    @Scheduled(fixedDelay = 300000)
    @Transactional
    public void createAndSendNotifications() {
        // Uses database routine as required by exam statement.
        jdbcTemplate.execute("CALL sp_generate_expiring_token_notifications()");
        dispatchPendingNotifications();
    }

    @Transactional
    public int dispatchPendingNotifications() {
        List<NotificationMessage> pending = notificationMessageRepository.findBySentFalse();
        for (NotificationMessage n : pending) {
            sendEmail(n);
            n.setSent(true);
            notificationMessageRepository.save(n);
        }
        return pending.size();
    }

    private void sendEmail(NotificationMessage notification) {
        String email = jdbcTemplate.queryForObject(
                "SELECT u.email FROM users u JOIN meters m ON m.user_id=u.id WHERE m.meter_number = ? LIMIT 1",
                String.class,
                notification.getMeterNumber()
        );
        if (email == null) {
            return;
        }
        SimpleMailMessage message = new SimpleMailMessage();
        if (!fromAddress.isBlank()) {
            message.setFrom(fromAddress);
        }
        message.setTo(email);
        message.setSubject("EUCL Token Expiry Alert");
        message.setText(notification.getMessage());
        mailSender.send(message);
    }
}
