package com.storefront.ecommerce.service;


import com.storefront.ecommerce.dto.ProductDto;
import com.storefront.ecommerce.dto.ProductRequestDto;
import com.storefront.ecommerce.dto.ProductsResponseDto;
import com.storefront.ecommerce.dto.ResponseDto;
import com.storefront.ecommerce.entity.ProductCategory;

public interface ProductService {

    ProductsResponseDto getProducts();
    ProductDto getProductById(long productId);
    ProductsResponseDto getProductsByCategory(ProductCategory category);
    ProductsResponseDto getProductsBySellerId(long sellerId);
    ProductDto addProduct(ProductRequestDto productRequestDto);
    ProductDto updateProduct(long productId, ProductRequestDto productRequestDto);
    ResponseDto deleteProductById(long productId);
}
