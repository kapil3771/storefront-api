package com.storefront.ecommerce.service;

import com.storefront.ecommerce.dto.*;

public interface AuthenticationService {

    CustomerDto registerCustomer(RegisterCustomerRequestDto registerCustomerRequestDto);
    SellerDto registerSeller(RegisterSellerRequestDto registerSellerRequestDto);
    AccessTokenDto login(LoginRequestDto loginRequestDto);
    ResponseDto logout(String token);
}
