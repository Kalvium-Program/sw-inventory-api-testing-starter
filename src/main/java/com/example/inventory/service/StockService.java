package com.example.inventory.service;

import com.example.inventory.model.Product;
import com.example.inventory.model.StockMovement;
import com.example.inventory.repository.ProductRepository;
import com.example.inventory.repository.StockMovementRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StockService {

    private final ProductRepository productRepository;
    private final StockMovementRepository stockMovementRepository;

    public StockService(ProductRepository productRepository, StockMovementRepository stockMovementRepository) {
        this.productRepository = productRepository;
        this.stockMovementRepository = stockMovementRepository;
    }

    @Transactional
    public void issueStock(Long productId, int quantity, String fail) throws Exception {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Product " + productId + " not found"));

        if (quantity > product.getStock()) {
            throw new IllegalStateException("Not enough stock for " + product.getSku());
        }

        product.reduceStock(quantity);
        productRepository.save(product);

        if ("after-stock".equals(fail)) {
            throw new IllegalStateException("Simulated failure after the stock update");
        }

        stockMovementRepository.save(new StockMovement(productId, quantity, "ISSUED"));

        if ("checked".equals(fail)) {
            throw new Exception("Simulated checked failure after both saves");
        }
    }
}
