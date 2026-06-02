package com.rk.bt1.repository;

import com.rk.bt1.entity.Product;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findBySku(String sku);

    @Modifying
    @Transactional
    @Query("""
        UPDATE Product p
        SET p.quantity = p.quantity + :quantity
        WHERE p.sku = :sku
    """)
    int increaseQuantity(
            @Param("sku") String sku,
            @Param("quantity") Integer quantity
    );

    @Modifying
    @Transactional
    @Query("""
        UPDATE Product p
        SET p.quantity = p.quantity - :quantity
        WHERE p.sku = :sku
        AND p.quantity >= :quantity
    """)
    int decreaseQuantity(
            @Param("sku") String sku,
            @Param("quantity") Integer quantity
    );

    @Query("""
        SELECT COALESCE(SUM(p.quantity), 0)
        FROM Product p
    """)
    Long getTotalQuantity();

    @Query("""
        SELECT COALESCE(SUM(p.quantity * p.price), 0)
        FROM Product p
    """)
    Double getTotalValue();
}