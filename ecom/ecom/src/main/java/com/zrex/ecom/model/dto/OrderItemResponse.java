package com.zrex.ecom.model.dto;

import java.math.BigDecimal;

public record OrderItemResponse(
        String productName,
        int qantity,
        BigDecimal totalPrice

) {
}
