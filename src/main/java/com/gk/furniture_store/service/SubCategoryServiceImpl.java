package com.gk.furniture_store.service;

import com.gk.furniture_store.dto.SubCategoryRequest;
import com.gk.furniture_store.dto.SubCategoryResponse;
import com.gk.furniture_store.entity.Category;
import com.gk.furniture_store.entity.Status;
import com.gk.furniture_store.entity.SubCategory;
import com.gk.furniture_store.exception.ResourceNotFoundException;
import com.gk.furniture_store.repository.CategoryRepository;
import com.gk.furniture_store.repository.SubCategoryRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubCategoryServiceImpl implements SubCategoryService {

    private final SubCategoryRepository subCategoryRepository;
    private final CategoryRepository categoryRepository;

    public SubCategoryServiceImpl(SubCategoryRepository subCategoryRepository, CategoryRepository categoryRepository) {
        this.subCategoryRepository = subCategoryRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    @Transactional
    public SubCategoryResponse createSubCategory(SubCategoryRequest request) {
        Category category = categoryRepository.findById(request.category().getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category not found with id: " + request.category().getId()));

        SubCategory subCategory = new SubCategory(request.name(), category, request.status());
        subCategoryRepository.save(subCategory);
        return new SubCategoryResponse(subCategory.getId(), subCategory.getName(), subCategory.getCategory(), subCategory.getStatus());
    }

    @Override
    public List<SubCategory> getAllSubCategories() {
        return subCategoryRepository.findAll();
    }

    @Override
    public SubCategoryResponse getSubCategoryById(Long id) {
        SubCategory subCategory = subCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SubCategory not found with id of: " + id));
        return new SubCategoryResponse(subCategory.getId(), subCategory.getName(), subCategory.getCategory(), subCategory.getStatus());
    }

    @Override
    public List<SubCategory> getSubCategoriesByCategoryId(Long categoryId) {
        return subCategoryRepository.findByCategoryId(categoryId);
    }

    @Override
    @Transactional
    public SubCategoryResponse updateSubCategory(Long id, SubCategoryRequest request) {
        SubCategory subCategory = subCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SubCategory not found with id of: " + id));
        subCategory.setName(request.name());

        Category category = categoryRepository.findById(request.category().getId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category not found with id: " + request.category().getId()));
        subCategory.setCategory(category);

        subCategory.setStatus(request.status());
        subCategoryRepository.save(subCategory);

        return new SubCategoryResponse(subCategory.getId(), subCategory.getName(), subCategory.getCategory(), subCategory.getStatus());
    }

    @Override
    @Transactional
    public SubCategoryResponse updateSubCategoryStatus(Long id, Status status) {
        SubCategory subCategory = subCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SubCategory not found with id of: " + id));
        subCategory.setStatus(status);
        subCategoryRepository.save(subCategory);
        return new SubCategoryResponse(subCategory.getId(), subCategory.getName(), subCategory.getCategory(), subCategory.getStatus());
    }

    @Override
    @Transactional
    public void deleteSubCategory(Long id) {
        subCategoryRepository.deleteById(id);
    }
}
