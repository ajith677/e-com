package com.ajith.e_commerce.repository;

import com.ajith.e_commerce.model.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;
import java.util.UUID;

public interface ProductRepository extends JpaRepository<Products, UUID> {
    @Query(value = """
            INSERT INTO Products (id, name, price, description, imageUrl, stock)
            VALUES(
                 gen_random_uuid(),
                :#{#product.name},
                :#{#product.price},
                :#{#product.description},
                :#{#product.imageUrl},
                :#{#product.stock}
            ) RETURNING *
            """, nativeQuery = true)
    Products createProduct(Products product);

//    @Query(value = """
//            SELECT * FROM products WHERE id = :id RETURNING *
//            """)
    @Query("""
            SELECT p FROM Products p WHERE p.id =:id
            """)
    Optional<Products> getProductById(@Param("id") UUID id);
}
