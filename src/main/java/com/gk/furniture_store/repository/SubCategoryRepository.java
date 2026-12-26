package com.gk.furniture_store.repository;

import ch.qos.logback.core.status.Status;
import com.gk.furniture_store.entity.SubCategory;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;

public interface SubCategoryRepository extends JpaRepository<SubCategory, Long> {
    boolean existsByCategoryId(Long id);
    List<SubCategory> findByCategoryId(Long id);
}
