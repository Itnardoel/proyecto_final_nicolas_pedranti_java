package com.nicolaspedranti.backend.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.nicolaspedranti.backend.model.Category;

public interface CategoryRepository extends JpaRepository<Category, Long> {

  List<Category> findAllByActiveTrue();

  List<Category> findAllByActiveFalse();

  Optional<Category> findByIdAndActiveTrue(Long id);

  Optional<Category> findByNameContainingIgnoreCaseAndActiveTrue(String name);

  boolean existsByNameAndActiveTrue(String name);
}
