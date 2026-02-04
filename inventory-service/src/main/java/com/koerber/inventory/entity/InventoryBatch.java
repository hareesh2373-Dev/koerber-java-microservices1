package com.koerber.inventory.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InventoryBatch {

    @Id
    private Long batchId;

    private Long productId;
    private String productName;
    private int quantity;
    private LocalDate expiryDate;
}

