package com.ecommerce.Ecommerce_Project.service;

import com.ecommerce.Ecommerce_Project.payload.CategoryDTO;
import com.ecommerce.Ecommerce_Project.payload.CategoryResponse;

public interface CategoryService {
    CategoryResponse getCategories(Integer pageNumber, Integer pageSize, String sortBy, String sortDir);
    CategoryDTO createCategory(CategoryDTO categoryDTO);
    CategoryDTO deleteCategory(long categoryId);

    CategoryDTO updateCategory(CategoryDTO category, long categoryId);
}
