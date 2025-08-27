package com.example.inventory.dto;

import com.example.inventory.entity.Product;

import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class ProductUpdateDTO {
    
    private String name;
    private String description;
    
    @Min(value = 0, message = "Quantity cannot be negative")
    private Integer quantity;
    
    private Product.ProductStatus status;
}
