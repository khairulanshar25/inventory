package com.example.inventory.service;

import com.example.inventory.dto.ProductCreateDTO;
import com.example.inventory.dto.ProductResponseDTO;
import com.example.inventory.dto.ProductUpdateDTO;
import com.example.inventory.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface ProductService {

    public ProductResponseDTO createProduct(ProductCreateDTO createDTO);

    @Transactional(readOnly = true)
    public ProductResponseDTO getProductById(Long id);

    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getAllProducts();

    @Transactional(readOnly = true)
    public Page<ProductResponseDTO> getProductsWithPagination(Pageable pageable);

    public ProductResponseDTO updateProduct(Long id, ProductUpdateDTO updateDTO);

    public void deleteProduct(Long id);

    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getProductsByStatus(Product.ProductStatus status);

    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getLowStockProducts(Integer threshold);

    @Transactional(readOnly = true)
    public Page<ProductResponseDTO> searchProducts(String keyword, Pageable pageable);

}
