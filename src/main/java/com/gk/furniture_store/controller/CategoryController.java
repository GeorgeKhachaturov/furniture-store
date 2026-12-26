package com.gk.furniture_store.controller;

import com.gk.furniture_store.dto.CategoryRequest;
import com.gk.furniture_store.dto.CategoryResponse;
import com.gk.furniture_store.entity.Category;
import com.gk.furniture_store.entity.Status;
import com.gk.furniture_store.repository.SubCategoryRepository;
import com.gk.furniture_store.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private final CategoryService categoryService;
    private final SubCategoryRepository subCategoryRepository;

    public CategoryController(CategoryService categoryService, SubCategoryRepository subCategoryRepository) {
        this.categoryService = categoryService;
        this.subCategoryRepository = subCategoryRepository;
    }

    @PostMapping
    public CategoryResponse createCategory(@Valid @RequestBody CategoryRequest request) {
        return categoryService.createCategory(request);
    }

    @GetMapping
    public List<Category> getAllCategories() {
        return categoryService.getAllCategories();
    }

    @GetMapping("/{categoryId}")
    public CategoryResponse getCategoryById(@PathVariable Long categoryId) {
        return categoryService.getCategoryById(categoryId);
    }

    @PostMapping("/{categoryId}")
    public CategoryResponse updateCategory(@PathVariable Long categoryId, @Valid @RequestBody CategoryRequest request) {
        return categoryService.updateCategory(categoryId, request);
    }

    @PostMapping("/{categoryId}/update-status")
    public CategoryResponse updateCategoryStatus(@PathVariable Long categoryId, Status status) {
        return categoryService.updateCategoryStatus(categoryId, status);
    }

    @DeleteMapping("/{categoryId}")
    public void deleteCategory(@PathVariable Long categoryId) {
        if (subCategoryRepository.existsByCategoryId(categoryId)) {
            throw new IllegalStateException("Cannot delete a category that still has subcategories");
        }
        categoryService.deleteCategory(categoryId);
    }
}
