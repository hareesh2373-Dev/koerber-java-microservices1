package com.koerber.inventory.factory;

import com.koerber.inventory.entity.InventoryBatch;
import com.koerber.inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ExpiryBasedInventoryStrategy implements InventoryStrategy {

    private final InventoryRepository repository;

    @Override
    public List<InventoryBatch> getBatches(Long productId) {
        return repository.findByProductIdOrderByExpiryDateAsc(productId);
    }
}
