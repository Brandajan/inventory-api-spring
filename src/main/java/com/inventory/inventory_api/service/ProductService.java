package com.inventory.inventory_api.service;

import com.inventory.inventory_api.entity.Product;
import com.inventory.inventory_api.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service // "Tohle je třída s byznys logikou"
public class ProductService {

    private final ProductRepository repository;

    // Tzv. Dependency Injection. Spring nám sem sám "dodá" ten repozitář.
    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public List<Product> getAllProducts() {
        return repository.findAll(); // Magie Spring Data JPA!
    }

    public Product addProduct(Product product) {
        return repository.save(product); // Uloží do databáze a vrátí produkt už s přiřazeným ID
    }
}