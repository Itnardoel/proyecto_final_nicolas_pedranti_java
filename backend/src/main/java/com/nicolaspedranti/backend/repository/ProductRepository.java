package com.nicolaspedranti.backend.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.nicolaspedranti.backend.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

  List<Product> findAllByActiveTrue();

  List<Product> findAllByActiveFalse();

  Optional<Product> findByIdAndActiveTrue(Long id);

  Optional<Product> findByNameContainingIgnoreCaseAndActiveTrue(String name);

  boolean existsByNameAndActiveTrue(String name);

  boolean existsByCategoryIdAndActiveTrue(Long categoryId);
}
