package com.mimitech.ecommerce.repository;

import com.mimitech.ecommerce.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    // 查找所有活跃产品
    @Query("SELECT p FROM Product p WHERE p.isActive = true ORDER BY p.createdAt DESC")
    List<Product> findAllActiveProducts();
    
    // 搜索产品
    @Query("SELECT p FROM Product p WHERE " +
           "p.isActive = true AND " +
           "(:keyword IS NULL OR p.name LIKE %:keyword% OR p.description LIKE %:keyword%) AND " +
           "(:categoryId IS NULL OR p.categoryId = :categoryId) AND " +
           "(:minPrice IS NULL OR p.price >= :minPrice) AND " +
           "(:maxPrice IS NULL OR p.price <= :maxPrice) " +
           "ORDER BY p.createdAt DESC")
    List<Product> searchProducts(
            @Param("keyword") String keyword,
            @Param("categoryId") Long categoryId,
            @Param("minPrice") BigDecimal minPrice,
            @Param("maxPrice") BigDecimal maxPrice,
            @Param("page") int page,
            @Param("size") int size);
    
    // 查找热门产品（按库存和创建时间排序）
    @Query("SELECT p FROM Product p WHERE p.isActive = true AND p.stock > 0 " +
           "ORDER BY p.stock DESC, p.createdAt DESC")
    List<Product> findPopularProducts(@Param("limit") int limit);
    
    // 根据分类查找产品
    List<Product> findByCategoryIdAndIsActiveTrue(Long categoryId);
    
    // 根据价格范围查找产品
    List<Product> findByPriceBetweenAndIsActiveTrue(BigDecimal minPrice, BigDecimal maxPrice);
    
    // 统计产品数量
    @Query("SELECT COUNT(p) FROM Product p WHERE p.isActive = true")
    long countActiveProducts();
    
    // 获取库存紧张的产品（库存小于10）
    @Query("SELECT p FROM Product p WHERE p.isActive = true AND p.stock > 0 AND p.stock < 10")
    List<Product> findLowStockProducts();
}
