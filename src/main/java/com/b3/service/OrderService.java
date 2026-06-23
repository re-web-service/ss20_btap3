package com.b3.service;

import com.b3.dto.OrderSummaryDTO;
import com.b3.entity.AppUser;
import com.b3.entity.OrderStatus;
import com.b3.entity.PurchaseOrder;
import com.b3.repository.PurchaseOrderRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OrderService {

    private final PurchaseOrderRepository orderRepository;

    public OrderService(PurchaseOrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public OrderSummaryDTO getMySummary(){

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        AppUser user = (AppUser) auth.getPrincipal();

        List<PurchaseOrder> completedOrders =
                orderRepository
                        .findByUserId(user.getId())
                        .stream()
                        .filter(order -> order.getStatus() == OrderStatus.COMPLETED)
                        .collect(Collectors.toList());

        Double totalSpent = completedOrders.stream()
                .flatMap(order -> order.getItems().stream())
                .mapToDouble(item -> item.getQuantity() * item.getUnitPrice())
                .sum();

        List<String> purchasedItems = completedOrders.stream()
                .flatMap(order -> order.getItems().stream())
                .map(item -> item.getProduct().getName())
                .distinct()
                .collect(Collectors.toList());

        return new OrderSummaryDTO(totalSpent, purchasedItems);
    }
}

