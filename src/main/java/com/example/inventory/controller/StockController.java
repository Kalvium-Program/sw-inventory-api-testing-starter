package com.example.inventory.controller;

import com.example.inventory.service.StockService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
public class StockController {

    private final StockService stockService;

    public StockController(StockService stockService) {
        this.stockService = stockService;
    }

    @PostMapping("/{id}/issue")
    public ResponseEntity<String> issue(@PathVariable Long id, @RequestParam int quantity,
                                        @RequestParam(defaultValue = "none") String fail) throws Exception {
        stockService.issueStock(id, quantity, fail);
        return ResponseEntity.ok("Issued " + quantity + " of product " + id);
    }
}
