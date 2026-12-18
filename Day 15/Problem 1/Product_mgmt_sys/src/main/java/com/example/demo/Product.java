// package com.example.demo.product;
package com.example.demo;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

@Entity
@Table(name = "products")
public class Product {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank(message = "name is required") @Size(max = 150)
    @Column(nullable = false, length = 150)
    private String name;
    @Size(max = 1000)
    private String description;
    @NotNull(message = "price is required") @DecimalMin(value = "0.01", message = "price must be greater than zero")
    @Digits(integer = 12, fraction = 2)
    @Column(nullable = false, precision = 14, scale = 2)
    private BigDecimal price;
    @NotNull(message = "quantity is required") @Min(value = 0, message = "quantity cannot be negative")
    @Column(nullable = false)
    private Integer quantity;
    @NotBlank(message = "category is required") @Size(max = 100)
    @Column(nullable = false, length = 100)
    private String category;
    @NotNull
    @Column(nullable = false)
    private Boolean active = true;

    public Product() {}
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public Boolean getActive() { return active; }
    public void setActive(Boolean active) { this.active = active; }
}
