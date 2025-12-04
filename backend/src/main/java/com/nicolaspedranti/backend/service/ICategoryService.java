package com.nicolaspedranti.backend.service;

import java.util.List;
import com.nicolaspedranti.backend.dto.CategoryDTO;

public interface ICategoryService {
  List<CategoryDTO> findAll();

  List<CategoryDTO> findAllDeleted();

  CategoryDTO findByName(String name);

  CategoryDTO findById(Long id);

  CategoryDTO create(CategoryDTO category);

  CategoryDTO update(Long id, CategoryDTO category);

  CategoryDTO delete(Long id);
}
