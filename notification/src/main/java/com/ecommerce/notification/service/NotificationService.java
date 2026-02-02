package com.ecommerce.notification.service;

import com.ecommerce.notification.dto.OrderEvent;
import com.ecommerce.notification.entity.Notification;
import com.ecommerce.notification.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class NotificationService {
    @Autowired
    private NotificationRepository notificationRepository;

    @KafkaListener(topics = "order-topic", groupId = "notification-group")
    public void consumeOrder(OrderEvent event) {
        log.info("\n=== Notification Service: New Order ===");
        log.info("Order ID: {}", event.getOrderId());
        log.info("Customer ID: {}", event.getProductId());
        log.info("Total Amount: ${}", event.getQuantity());
        Notification notification = new Notification();
        notification.setOrderId(event.getOrderId());
        notification.setMessage("Order " + event.getOrderId() + " placed successfully!");
        notification.setStatus("SENT");
        notificationRepository.save(notification);
    }
}

