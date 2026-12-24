package com.gk.furniture_store.repository;

import com.gk.furniture_store.entity.Category;
import com.gk.furniture_store.entity.Status;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}
