package com.koerber.inventory.factory;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class InventoryStrategyFactory {

    private final ExpiryBasedInventoryStrategy expiryStrategy;

    public InventoryStrategy getStrategy() {
        return expiryStrategy;
    }
}

