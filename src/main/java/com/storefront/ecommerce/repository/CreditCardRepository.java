package com.storefront.ecommerce.repository;

import com.storefront.ecommerce.entity.CreditCard;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CreditCardRepository extends JpaRepository<CreditCard, Long> {
}
