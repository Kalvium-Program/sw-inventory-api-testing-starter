package com.example.inventory.service;

import com.example.inventory.dto.PageResponse;
import com.example.inventory.dto.ProductRequest;
import com.example.inventory.dto.ProductResponse;
import com.example.inventory.exception.BadRequestException;
import com.example.inventory.exception.DuplicateSkuException;
import com.example.inventory.exception.ResourceNotFoundException;
import com.example.inventory.model.Product;
import com.example.inventory.model.Supplier;
import com.example.inventory.repository.ProductRepository;
import com.example.inventory.repository.SupplierRepository;
import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    private static final Logger log = LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository productRepository;
    private final SupplierRepository supplierRepository;

    public ProductService(ProductRepository productRepository, SupplierRepository supplierRepository) {
        this.productRepository = productRepository;
        this.supplierRepository = supplierRepository;
    }

    public PageResponse<ProductResponse> findPage(int page, int size, String sort) {
        Page<Product> result = productRepository.findAll(PageRequest.of(page, size, Sort.by(sort)));
        return new PageResponse<>(
                result.getContent().stream().map(this::toResponse).toList(),
                result.getNumber(),
                result.getSize(),
                result.getTotalElements());
    }

    public void delete(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product " + id + " not found");
        }
        productRepository.deleteById(id);
    }

    public ProductResponse findById(Long id) {
        return productRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Product " + id + " not found"));
    }

    public List<ProductResponse> findByCategory(String category) {
        return productRepository.findByCategory(category).stream().map(this::toResponse).toList();
    }

    public List<ProductResponse> findLowStock(int below) {
        return productRepository.findByStockLessThan(below).stream().map(this::toResponse).toList();
    }

    public List<ProductResponse> search(String text) {
        return productRepository.findByNameContainingIgnoreCase(text).stream().map(this::toResponse).toList();
    }

    public ProductResponse create(ProductRequest request) {
        if (productRepository.existsBySku(request.sku())) {
            throw new DuplicateSkuException(request.sku());
        }
        Supplier supplier = supplierRepository.findById(request.supplierId())
                .orElseThrow(() -> new BadRequestException("Supplier " + request.supplierId() + " does not exist"));
        Product product = new Product(request.sku(), request.name(), request.category(),
                request.price(), request.stock(), supplier);
        Product saved = productRepository.save(product);
        log.info("Created product id={} sku={}", saved.getId(), saved.getSku());
        return toResponse(saved);
    }

    private ProductResponse toResponse(Product p) {
        return new ProductResponse(p.getId(), p.getSku(), p.getName(), p.getCategory(),
                p.getPrice(), p.getStock(), p.getReorderLevel(), p.getSupplier().getId(), p.getSupplier().getName());
    }
}
