package com.ecom.amazon.service;

import com.ecom.amazon.entity.Category;
import com.ecom.amazon.payload.CategoryDTO;
import com.ecom.amazon.payload.CategoryResponse;

import java.util.List;

public interface CategoryService {

    CategoryResponse getAllCategory(Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    CategoryDTO getCategoryById(Long id);

    CategoryDTO createCategory(CategoryDTO categoryDTO);

    CategoryDTO deleteCategory(Long categoryId);

    CategoryDTO updateCategory(CategoryDTO categoryDTO, Long categoryId);
}
