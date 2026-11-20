package com.storefront.ecommerce.api;


import com.storefront.ecommerce.dto.*;
import com.storefront.ecommerce.service.AuthenticationService;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthenticationApi {

    private final AuthenticationService authenticationService;

    @PostMapping("/register/customer")
    @SecurityRequirements
    public CustomerDto registerCustomer(@Valid @RequestBody RegisterCustomerRequestDto registerCustomerRequestDto) {
        return authenticationService.registerCustomer(registerCustomerRequestDto);
    }

    @PostMapping("/register/seller")
    @SecurityRequirements
    public SellerDto registerSeller(@Valid @RequestBody RegisterSellerRequestDto registerSellerRequestDto) {
        return authenticationService.registerSeller(registerSellerRequestDto);
    }

    @PostMapping("/login")
    @SecurityRequirements
    public AccessTokenDto login(@Valid @RequestBody LoginRequestDto loginRequestDto) {
        return authenticationService.login(loginRequestDto);
    }

    @PostMapping("/logout")
    public ResponseDto logout(@Parameter(hidden = true) @RequestHeader("Authorization") String authorization) {
        return authenticationService.logout(authorization.substring(7));
    }
}
