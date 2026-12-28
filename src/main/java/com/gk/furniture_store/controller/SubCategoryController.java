package com.gk.furniture_store.controller;

import com.gk.furniture_store.dto.SubCategoryRequest;
import com.gk.furniture_store.dto.SubCategoryResponse;
import com.gk.furniture_store.entity.Status;
import com.gk.furniture_store.entity.SubCategory;
import com.gk.furniture_store.service.SubCategoryService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subcategories")
public class SubCategoryController {

    private final SubCategoryService subCategoryService;

    public SubCategoryController(SubCategoryService subCategoryService) {
        this.subCategoryService = subCategoryService;
    }

    @GetMapping
    public List<SubCategory> getAllSubCategories() {
        return subCategoryService.getAllSubCategories();
    }

    @GetMapping("/{id}")
    public SubCategoryResponse getSubCategoryById(@PathVariable Long id) {
        return subCategoryService.getSubCategoryById(id);
    }

    @PostMapping
    public SubCategoryResponse createSubCategory(@Valid @RequestBody SubCategoryRequest request) {
        return subCategoryService.createSubCategory(request);
    }

    @GetMapping("/categories/{categoryId}")
    public List<SubCategory> getSubCategoriesByCategoryId(@PathVariable Long categoryId) {
        return subCategoryService.getSubCategoriesByCategoryId(categoryId);
    }

    @PutMapping("/{id}")
    public SubCategoryResponse updateSubCategory(
            @PathVariable Long id,
            @Valid @RequestBody SubCategoryRequest request
    ) {
        return subCategoryService.updateSubCategory(id, request);
    }

    @PutMapping("/{id}/status")
    public SubCategoryResponse updateSubCategoryStatus(
            @PathVariable Long id,
            @RequestParam("status") Status status) {
       return subCategoryService.updateSubCategoryStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public void deleteSubCategory(@PathVariable Long id) {
        subCategoryService.deleteSubCategory(id);
    }
}
