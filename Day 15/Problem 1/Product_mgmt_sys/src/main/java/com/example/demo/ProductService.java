package com.example.demo;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product create(Product product) {
        return repository.save(product);
    }

    public List<Product> findAll() {
        return repository.findAll();
    }

    public Product findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found: " + id));
    }

    public List<Product> findByCategory(String category) {
        return repository.findByCategoryIgnoreCase(category);
    }

    public Product update(Long id, Product input) {
        Product product = findById(id);

        product.setName(input.getName());
        product.setDescription(input.getDescription());
        product.setPrice(input.getPrice());
        product.setQuantity(input.getQuantity());
        product.setCategory(input.getCategory());
        product.setActive(input.getActive());

        return repository.save(product);
    }

    public void delete(Long id) {
        repository.delete(findById(id));
    }
}