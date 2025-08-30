package com.ajith.e_commerce.service;

import com.ajith.e_commerce.model.Products;
import com.ajith.e_commerce.repository.ProductRepository;
import exception.customException.ServiceException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    public Products createProduct(@Valid Products product) {
        return productRepository.save(product);
    }

    public Products getProductById(UUID id) {
        return productRepository.getProductById(id).orElseThrow(()->new ServiceException("product not found"));
    }

    public void deleteById(UUID id) {
        productRepository.getProductById(id).orElseThrow(()->new ServiceException("product not found"));
        productRepository.deleteById(id);
    }
}
