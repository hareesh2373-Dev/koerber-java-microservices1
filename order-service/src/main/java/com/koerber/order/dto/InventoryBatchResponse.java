package com.koerber.order.dto;

import lombok.Data;

@Data
public class InventoryBatchResponse {

    private Long batchId;
    private Long productId;
    private String productName;
    private Integer quantity;
}
