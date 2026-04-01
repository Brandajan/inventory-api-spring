package com.inventory.inventory_api.controller;

import com.inventory.inventory_api.entity.Product;
import com.inventory.inventory_api.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products") // Všechny adresy v této třídě budou začínat takto
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET požadavek: Přečte data (Vrátí všechny produkty)
    @GetMapping
    public List<Product> getProducts() {
        return productService.getAllProducts();
    }

    // POST požadavek: Vytvoří nová data
    @PostMapping
    public Product createProduct(@RequestBody Product product) {
        // @RequestBody znamená, že Spring vezme příchozí JSON z Postmana
        // a automaticky ho převede na náš Java objekt Product!
        return productService.addProduct(product);
    }
}
