package com.zrex.ecom.model.dto;

public record OrderItemRequest(
        int productId,
        int quantity
) {
}
