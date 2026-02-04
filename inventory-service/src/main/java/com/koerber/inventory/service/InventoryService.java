package com.koerber.inventory.service;

import com.koerber.inventory.entity.InventoryBatch;
import com.koerber.inventory.factory.InventoryStrategyFactory;
import com.koerber.inventory.repository.InventoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final InventoryStrategyFactory factory;
    private final InventoryRepository repository;

    public List<InventoryBatch> getInventory(Long productId) {
        return factory.getStrategy().getBatches(productId);
    }

    public void updateInventory(Long batchId, int qty) {
        InventoryBatch batch = repository.findById(batchId).orElseThrow();
        batch.setQuantity(batch.getQuantity() - qty);
        repository.save(batch);
    }
}

