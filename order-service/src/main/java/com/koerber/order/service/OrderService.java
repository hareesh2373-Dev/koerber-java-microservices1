package com.koerber.order.service;

import com.koerber.order.dto.InventoryBatchResponse;
import com.koerber.order.dto.OrderRequest;
import com.koerber.order.entity.Order;
import com.koerber.order.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository repository;
    private final RestTemplate restTemplate;

    public Order placeOrder(OrderRequest request) {

        InventoryBatchResponse[] batches =
                restTemplate.getForObject(
                        "http://localhost:8081/inventory/" + request.getProductId(),
                        InventoryBatchResponse[].class
                );

        InventoryBatchResponse batch = batches[0];

        restTemplate.postForObject(
                "http://localhost:8081/inventory/update?batchId=" +
                        batch.getBatchId() + "&quantity=" + request.getQuantity(),
                null,
                Void.class
        );

        Order order = new Order();
        order.setProductId(request.getProductId());
        order.setProductName(batch.getProductName());
        order.setQuantity(request.getQuantity());
        order.setStatus("PLACED");
        order.setOrderDate(LocalDate.now());

        return repository.save(order);
    }

}

