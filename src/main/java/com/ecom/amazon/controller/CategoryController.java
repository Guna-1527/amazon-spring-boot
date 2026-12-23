
package com.ecom.amazon.controller;

import com.ecom.amazon.config.AppConstants;
import com.ecom.amazon.entity.Category;
import com.ecom.amazon.payload.CategoryDTO;
import com.ecom.amazon.payload.CategoryResponse;
import com.ecom.amazon.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CategoryController {

    private final CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    // 1. Fetch all categories
    @GetMapping("/categories")
    public ResponseEntity<CategoryResponse> getAllCategories(
            @RequestParam(name = "pageNumber", defaultValue = AppConstants.PAGE_NUMBER, required = false) Integer pageNumber,
            @RequestParam(name = "pageSize", defaultValue = AppConstants.PAGE_SIZE, required = false) Integer pageSize,
            @RequestParam(name = "sortBy", defaultValue = AppConstants.SORT_CATEGORIES_BY, required = false) String sortBy,
            @RequestParam(name = "sortOrder", defaultValue = AppConstants.SORT_DIR, required = false) String sortOrder) {

        CategoryResponse categories = categoryService.getAllCategory(pageNumber, pageSize, sortBy, sortOrder);

        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    // 2. Fetch category by ID
    @GetMapping("/category/{id}")
    public ResponseEntity<CategoryDTO> getCategoryById(
            @PathVariable Long id) {

        CategoryDTO categoryDTO = categoryService.getCategoryById(id);

        return new ResponseEntity<>(categoryDTO, HttpStatus.OK);
    }

    // 3. Create category
    @PostMapping("/create-category")
    public ResponseEntity<CategoryDTO> createCategory(
            @Valid @RequestBody CategoryDTO category) {

        CategoryDTO createdCategory = categoryService.createCategory(category);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdCategory);
    }

    // 4. Update category
    @PutMapping("/update-category/{id}")
    public ResponseEntity<CategoryDTO> updateCategory(
            @PathVariable Long id,
            @RequestBody CategoryDTO categoryDTO) {

        CategoryDTO updateCategory = categoryService.updateCategory(categoryDTO, id);
        return new ResponseEntity<>(updateCategory, HttpStatus.OK);
    }

    // 5. Delete category - YOUR PRACTICE
    @DeleteMapping("/delete-category/{id}")
    public ResponseEntity<CategoryDTO> deleteCategory(@PathVariable Long id) {

        CategoryDTO deletedCategory = categoryService.deleteCategory(id);
        return new ResponseEntity<>(deletedCategory, HttpStatus.OK);
    }
}
