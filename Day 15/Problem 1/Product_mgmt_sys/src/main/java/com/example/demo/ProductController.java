// package com.example.inventory.product;
package com.example.demo;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;
    public ProductController(ProductService service) { this.service = service; }
    @PostMapping
    public ResponseEntity<Product> create(@Valid @RequestBody Product product) {
        Product created = service.create(product);
        return ResponseEntity.created(URI.create("/api/products/" + created.getId())).body(created);
    }
    @GetMapping public List<Product> list() { return service.findAll(); }
    @GetMapping("/{id}") public Product get(@PathVariable Long id) { return service.findById(id); }
    @GetMapping("/category/{category}") public List<Product> byCategory(@PathVariable String category) { return service.findByCategory(category); }
    @PutMapping("/{id}") public Product update(@PathVariable Long id, @Valid @RequestBody Product product) { return service.update(id, product); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id) { service.delete(id); return ResponseEntity.noContent().build(); }
}
