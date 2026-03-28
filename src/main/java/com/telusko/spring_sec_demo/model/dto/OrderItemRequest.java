package com.telusko.spring_sec_demo.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {
}
