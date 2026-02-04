package com.koerber.inventory.factory;

import com.koerber.inventory.entity.InventoryBatch;

import java.util.List;

public interface InventoryStrategy {
    List<InventoryBatch> getBatches(Long productId);
}

