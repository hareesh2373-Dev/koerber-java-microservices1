package com.koerber.inventory.Controller;

import com.koerber.inventory.entity.InventoryBatch;
import com.koerber.inventory.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService service;

    @GetMapping("/{productId}")
    public List<InventoryBatch> getInventory(@PathVariable Long productId) {
        return service.getInventory(productId);
    }

    @PostMapping("/update")
    public void update(@RequestParam Long batchId, @RequestParam int quantity) {
        service.updateInventory(batchId, quantity);
    }
}

