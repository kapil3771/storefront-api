package com.storefront.ecommerce.repository;

import com.storefront.ecommerce.entity.Role;
import com.storefront.ecommerce.entity.RoleName;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {

    Optional<Role> findByName(RoleName name);
}
