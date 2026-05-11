package com.example.ecommerce.backend.product.repository;

import com.example.ecommerce.backend.product.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

/**
 * Repository for product catalog persistence operations.
 *
 * @author Pial Kanti Samadder
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    /**
     * Checks whether a product already exists for the supplied SKU.
     *
     * @param sku product stock keeping unit
     * @return {@code true} when the SKU is already used
     */
    boolean existsBySku(String sku);

    @Query(value = """
    SELECT p.* FROM products p 
    WHERE p.category_id IN (SELECT c.id FROM categories c WHERE c.name = :categoryName)
    AND p.price BETWEEN (:price - 100) AND (:price + 100) 
    AND p.id NOT IN (:cartProductIds) 
    AND p.id NOT IN (:excludeList) 
    ORDER BY levenshtein(CAST(p.name AS text), CAST(:currentName AS text)) ASC 
    LIMIT 1
    """, nativeQuery = true)
    Optional<Product> findTopRelatedProduct(
            @Param("categoryName") String categoryName,
            @Param("price") Double price,
            @Param("currentName") String currentName,
            @Param("cartProductIds") List<Long> cartProductIds,
            @Param("excludeList") List<Long> excludeList
    );
}
