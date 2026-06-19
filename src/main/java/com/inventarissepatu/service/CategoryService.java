package com.inventarissepatu.service;

import com.inventarissepatu.entity.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoryService {
    Page<Category> findAll(Pageable pageable);
    Page<Category> search(String keyword, Pageable pageable);
    Category findById(Long id);
    Category save(Category category);
    void deleteById(Long id);
}
