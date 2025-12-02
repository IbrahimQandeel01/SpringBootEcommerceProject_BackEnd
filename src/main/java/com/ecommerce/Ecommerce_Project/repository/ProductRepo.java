package com.ecommerce.Ecommerce_Project.repository;

import com.ecommerce.Ecommerce_Project.model.Category;
import com.ecommerce.Ecommerce_Project.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {
    Page<Product> findByCategory(Pageable pageDetails, Category category);

    Page<Product> findByProductNameLikeIgnoreCase(Pageable pageDetails,String s);
}
