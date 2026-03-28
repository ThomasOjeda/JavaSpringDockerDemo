package com.telusko.spring_sec_demo.dao;

import com.telusko.spring_sec_demo.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {

    @Query("SELECT p from Product p WHERE " +
            "LOWER(p.name) LIKE LOWER (CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.description) LIKE LOWER (CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.brand) LIKE LOWER (CONCAT('%', :keyword, '%')) OR " +
            "LOWER(p.category) LIKE LOWER (CONCAT('%', :keyword, '%'))")
    @Transactional
    List<Product> searchProducts(String keyword);
}
