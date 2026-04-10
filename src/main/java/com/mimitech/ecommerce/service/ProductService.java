package com.mimitech.ecommerce.service;

import com.mimitech.ecommerce.model.Product;
import com.mimitech.ecommerce.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    
    // 获取所有产品
    public List<Product> getAllProducts() {
        return productRepository.findAllActiveProducts();
    }
    
    // 根据ID获取产品
    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("产品不存在，ID: " + id));
    }
    
    // 创建新产品
    @Transactional
    public Product createProduct(Product product) {
        validateProduct(product);
        
        // 设置默认值
        if (product.getIsActive() == null) {
            product.setIsActive(true);
        }
        if (product.getStock() == null) {
            product.setStock(0);
        }
        
        product.setCreatedAt(LocalDateTime.now());
        product.setUpdatedAt(LocalDateTime.now());
        
        return productRepository.save(product);
    }
    
    // 更新产品
    @Transactional
    public Product updateProduct(Long id, Product productDetails) {
        Product product = getProductById(id);
        
        // 更新字段
        if (productDetails.getName() != null) {
            product.setName(productDetails.getName());
        }
        if (productDetails.getDescription() != null) {
            product.setDescription(productDetails.getDescription());
        }
        if (productDetails.getPrice() != null) {
            validatePrice(productDetails.getPrice());
            product.setPrice(productDetails.getPrice());
        }
        if (productDetails.getStock() != null) {
            validateStock(productDetails.getStock());
            product.setStock(productDetails.getStock());
        }
        if (productDetails.getCategoryId() != null) {
            product.setCategoryId(productDetails.getCategoryId());
        }
        if (productDetails.getImageUrl() != null) {
            product.setImageUrl(productDetails.getImageUrl());
        }
        if (productDetails.getIsActive() != null) {
            product.setIsActive(productDetails.getIsActive());
        }
        
        product.setUpdatedAt(LocalDateTime.now());
        return productRepository.save(product);
    }
    
    // 删除产品（软删除）
    @Transactional
    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        product.setIsActive(false);
        product.setUpdatedAt(LocalDateTime.now());
        productRepository.save(product);
    }
    
    // 搜索产品
    public List<Product> searchProducts(String keyword, Long categoryId, BigDecimal minPrice, BigDecimal maxPrice, int page, int size) {
        return productRepository.searchProducts(keyword, categoryId, minPrice, maxPrice, page, size);
    }
    
    // 更新库存
    @Transactional
    public Product updateStock(Long id, Integer quantity) {
        Product product = getProductById(id);
        
        if (quantity >= 0) {
            product.setStock(quantity);
        } else {
            // 负数表示减少库存
            product.decreaseStock(-quantity);
        }
        
        product.setUpdatedAt(LocalDateTime.now());
        return productRepository.save(product);
    }
    
    // 获取热门产品
    public List<Product> getPopularProducts(int limit) {
        return productRepository.findPopularProducts(limit);
    }
    
    // 检查产品可用性
    public boolean isProductAvailable(Long id) {
        Optional<Product> productOpt = productRepository.findById(id);
        return productOpt.map(Product::isAvailable).orElse(false);
    }
    
    // 验证产品数据
    private void validateProduct(Product product) {
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("产品名称不能为空");
        }
        if (product.getPrice() == null) {
            throw new IllegalArgumentException("产品价格不能为空");
        }
        validatePrice(product.getPrice());
        if (product.getStock() != null) {
            validateStock(product.getStock());
        }
    }
    
    private void validatePrice(BigDecimal price) {
        if (price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("产品价格不能为负数");
        }
        if (price.compareTo(new BigDecimal("1000000")) > 0) {
            throw new IllegalArgumentException("产品价格不能超过100万");
        }
    }
    
    private void validateStock(Integer stock) {
        if (stock < 0) {
            throw new IllegalArgumentException("库存不能为负数");
        }
        if (stock > 100000) {
            throw new IllegalArgumentException("库存不能超过10万");
        }
    }
}
