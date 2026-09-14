package com.storefront.ecommerce.config;

import com.storefront.ecommerce.entity.RoleName;
import com.storefront.ecommerce.entity.SuperAdmin;
import com.storefront.ecommerce.repository.RoleRepository;
import com.storefront.ecommerce.repository.SuperAdminRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SuperAdminInitializer implements CommandLineRunner {

    private final SuperAdminRepository superAdminRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.bootstrap.admin-password}")
    private String adminPassword;

    @Override
    public void run(String... args) {
        if (adminPassword.isBlank() || superAdminRepository.findByUsername("superadmin").isPresent()) {
            return;
        }

        SuperAdmin superAdmin = new SuperAdmin();
        superAdmin.setUsername("superadmin");
        superAdmin.setEmail("superadmin@example.com");
        superAdmin.setPassword(passwordEncoder.encode(adminPassword));
        superAdmin.setRole(roleRepository.findByName(RoleName.SUPERADMIN).orElseThrow());
        superAdminRepository.save(superAdmin);
    }
}
