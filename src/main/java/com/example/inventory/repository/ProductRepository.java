package com.example.inventory.repository;

import com.example.inventory.model.Product;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByCategory(String category);

    List<Product> findByStockLessThan(int stock);

    List<Product> findByNameContainingIgnoreCase(String text);

    boolean existsBySku(String sku);
}
