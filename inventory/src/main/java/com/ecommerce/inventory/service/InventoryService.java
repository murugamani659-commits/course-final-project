package com.ecommerce.inventory.service;


import com.ecommerce.inventory.dto.OrderEvent;
import com.ecommerce.inventory.entity.Inventory;
import com.ecommerce.inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {
    @Autowired
    private InventoryRepository inventoryRepository;

    @KafkaListener(topics = "order-topic", groupId = "inventory-group")
    public void consumeOrder(OrderEvent event) {
        log.info("Order ID: {}", event.getOrderId());
        log.info("Customer ID: {}", event.getProductId());
        log.info("Total Amount: ${}", event.getQuantity());
        Inventory inventory = inventoryRepository.findById(event.getProductId()).orElseThrow();
        inventory.setAvailableQuantity(inventory.getAvailableQuantity() - event.getQuantity());
        inventoryRepository.save(inventory);
    }

    public List<Inventory> getAllProducts() {
        return inventoryRepository.findAll();
    }

}