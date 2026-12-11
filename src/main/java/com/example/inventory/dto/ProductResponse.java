package com.example.inventory.dto;

import java.math.BigDecimal;

public record ProductResponse(Long id, String sku, String name, String category,
                              BigDecimal price, int stock, int reorderLevel, Long supplierId, String supplierName) {
}
