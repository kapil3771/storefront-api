package com.storefront.ecommerce.dto;

import com.storefront.ecommerce.entity.AddressType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
public class RegisterAddressRequestDto extends AddressRequestDto {

    @NotNull
    private AddressType type;
}
