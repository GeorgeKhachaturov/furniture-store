package com.gk.furniture_store.service;

import com.gk.furniture_store.dto.CategoryRequest;
import com.gk.furniture_store.dto.CategoryResponse;
import com.gk.furniture_store.entity.Category;
import com.gk.furniture_store.entity.Status;

import java.util.List;

public interface CategoryService {
    //// --- Admin methods --- ////
    CategoryResponse createCategory(CategoryRequest request);

    List<Category> getAllCategories();

    CategoryResponse getCategoryById(Long id);

    CategoryResponse updateCategory(Long id, CategoryRequest request);

    CategoryResponse updateCategoryStatus(Long id, Status status);

    void deleteCategory(Long id);
}
