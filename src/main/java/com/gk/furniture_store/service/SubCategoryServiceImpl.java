package com.gk.furniture_store.service;

import com.gk.furniture_store.dto.SubCategoryRequest;
import com.gk.furniture_store.dto.SubCategoryResponse;
import com.gk.furniture_store.entity.Status;
import com.gk.furniture_store.entity.SubCategory;
import com.gk.furniture_store.exception.ResourceNotFoundException;
import com.gk.furniture_store.repository.SubCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubCategoryServiceImpl implements SubCategoryService {

    private final SubCategoryRepository subCategoryRepository;

    public SubCategoryServiceImpl(SubCategoryRepository subCategoryRepository) {
        this.subCategoryRepository = subCategoryRepository;
    }

    @Override
    public SubCategoryResponse createSubCategory(SubCategoryRequest request) {
        SubCategory subCategory = new SubCategory(request.name(), request.category(), request.status());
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
    public SubCategoryResponse updateSubCategory(Long id, SubCategoryRequest request) {
        SubCategory subCategory = subCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SubCategory not found with id of: " + id));
        subCategory.setName(request.name());
        subCategory.setCategory(request.category());
        subCategory.setStatus(request.status());
        subCategoryRepository.save(subCategory);

        return new SubCategoryResponse(subCategory.getId(), subCategory.getName(), subCategory.getCategory(), subCategory.getStatus());
    }

    @Override
    public SubCategoryResponse updateSubCategoryStatus(Long id, Status status) {
        SubCategory subCategory = subCategoryRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("SubCategory not found with id of: " + id));
        subCategory.setStatus(status);
        subCategoryRepository.save(subCategory);
        return new SubCategoryResponse(subCategory.getId(), subCategory.getName(), subCategory.getCategory(), subCategory.getStatus());
    }

    @Override
    public void deleteSubCategory(Long id) {
        subCategoryRepository.deleteById(id);
    }
}
