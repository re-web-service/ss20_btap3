package com.b3.controller;

import com.b3.dto.OrderSummaryDTO;
import com.b3.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/inventory/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) { this.orderService = orderService; }

    @GetMapping("/my-summary")
    public ResponseEntity<OrderSummaryDTO> summary(){
        return ResponseEntity.ok(orderService.getMySummary());
    }
}

