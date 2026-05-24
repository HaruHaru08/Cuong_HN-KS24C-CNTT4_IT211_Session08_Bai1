package com.example.it211_session08_bai01.repository;

import com.example.it211_session08_bai01.model.entity.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {
    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.quantity = p.quantity + :quantity WHERE p.sku = :sku")
    int stockIn(@Param("sku") String sku, @Param("quantity") Integer quantity);

    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.quantity = p.quantity - :quantity WHERE p.sku = :sku AND p.quantity >= :quantity")
    int stockOut(@Param("sku") String sku, @Param("quantity") Integer quantity);

    @Query("SELECT COALESCE(SUM(p.quantity), 0) FROM Product p")
    Long getTotalQuantity();

    @Query("SELECT COALESCE(SUM(p.quantity * p.price), 0) FROM Product p")
    Double getTotalValue();
}
