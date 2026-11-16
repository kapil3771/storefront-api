package com.storefront.ecommerce.repository;

import com.storefront.ecommerce.entity.TokenBlacklist;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TokenBlacklistRepository extends JpaRepository<TokenBlacklist, String> {
}
