package com.gk.furniture_store.service;

import com.gk.furniture_store.dto.SubCategoryRequest;
import com.gk.furniture_store.dto.SubCategoryResponse;
import com.gk.furniture_store.entity.Status;
import com.gk.furniture_store.entity.SubCategory;

import java.util.List;

public interface SubCategoryService {
    //// --- Admin methods --- ////
    SubCategoryResponse createSubCategory(SubCategoryRequest request);

    List<SubCategory> getAllSubCategories();

    SubCategoryResponse getSubCategoryById(Long id);

    List<SubCategory> getSubCategoriesByCategoryId(Long categoryId);

    SubCategoryResponse updateSubCategory(Long id, SubCategoryRequest request);

    SubCategoryResponse updateSubCategoryStatus(Long id, Status status);

    void deleteSubCategory(Long id);
}
