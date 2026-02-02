package com.ecommerce.inventory.config;

import com.ecommerce.inventory.entity.Inventory;
import com.ecommerce.inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataInitializer implements CommandLineRunner {
    private final InventoryRepository productRepository;

    @Override
    public void run(String... args) {
        if (productRepository.count() == 0) {
            productRepository.save(new Inventory("PROD-1", "Laptop", 10));
            productRepository.save(new Inventory( "PROD-2", "Mouse", 50));
            productRepository.save(new Inventory( "PROD-3", "Keyboard", 30));
            log.info("Initial inventory data loaded");
        }
    }
}
