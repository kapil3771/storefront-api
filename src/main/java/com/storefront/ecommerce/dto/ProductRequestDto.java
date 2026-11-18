package com.storefront.ecommerce.dto;

import com.storefront.ecommerce.entity.ProductCategory;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ProductRequestDto {

    private String productName;
    private double price;
    private String description;
    private String manufacturer;
    private int quantity;

    @NotNull
    private ProductCategory category;

    private String status;
}
