package com.storefront.ecommerce.dto;

import com.storefront.ecommerce.entity.OrderStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderRequestDto {

    @NotNull
    private OrderStatus orderStatus;
}
