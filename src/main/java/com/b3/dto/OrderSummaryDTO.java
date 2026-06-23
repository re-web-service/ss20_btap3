package com.b3.dto;

import java.util.List;

public class OrderSummaryDTO {

    private Double totalSpent;
    private java.util.List<String> purchasedItems;

    public OrderSummaryDTO(Double totalSpent, java.util.List<String> purchasedItems) {
        this.totalSpent = totalSpent;
        this.purchasedItems = purchasedItems;
    }

    public Double getTotalSpent() { return totalSpent; }
    public java.util.List<String> getPurchasedItems() { return purchasedItems; }
}

