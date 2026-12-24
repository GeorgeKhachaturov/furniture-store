package com.gk.furniture_store.service;

import com.gk.furniture_store.dto.CategoryRequest;
import com.gk.furniture_store.dto.CategoryResponse;
import com.gk.furniture_store.entity.Category;
import com.gk.furniture_store.entity.Status;
import com.gk.furniture_store.exception.ResourceNotFoundException;
import com.gk.furniture_store.repository.CategoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    @Transactional
    public CategoryResponse createCategory(CategoryRequest request) {
        Category newCategory = new Category(request.name(), request.status());
        categoryRepository.save(newCategory);
        return new CategoryResponse(newCategory.getId(), newCategory.getName(), newCategory.getStatus());
    }

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public CategoryResponse getCategoryById(Long id) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));

        return new CategoryResponse(category.getId(), category.getName(), category.getStatus());
    }

    @Override
    @Transactional
    public CategoryResponse updateCategory(Long id, CategoryRequest request) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        category.setName(request.name());
        category.setStatus(request.status());
        return new CategoryResponse(category.getId(), category.getName(), category.getStatus());
    }

    @Override
    @Transactional
    public CategoryResponse updateCategoryStatus(Long id, Status status) {
        Category category = categoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found with id: " + id));
        category.setStatus(status);
        return new CategoryResponse(category.getId(), category.getName(), category.getStatus());
    }

    @Override
    @Transactional
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
}
