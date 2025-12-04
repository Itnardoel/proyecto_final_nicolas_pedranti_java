package com.nicolaspedranti.backend.controller;

import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.nicolaspedranti.backend.dto.CategoryDTO;
import com.nicolaspedranti.backend.service.ICategoryService;
import jakarta.validation.Valid;

@Controller
@RequestMapping("/api/category")
public class CategoryController {

  private final ICategoryService categoryService;

  public CategoryController(ICategoryService categoryService) {
    this.categoryService = categoryService;
  }

  @GetMapping
  public ResponseEntity<List<CategoryDTO>> findAll() {
    return ResponseEntity.ok(categoryService.findAll());
  }

  @GetMapping("/deleted")
  public ResponseEntity<List<CategoryDTO>> findAllDeleted() {
    return ResponseEntity.ok(categoryService.findAllDeleted());
  }

  @GetMapping("/{id}")
  public ResponseEntity<CategoryDTO> findById(@PathVariable Long id) {
    return ResponseEntity.ok(categoryService.findById(id));
  }

  @GetMapping("/search")
  public ResponseEntity<CategoryDTO> findByName(@RequestParam String name) {
    return ResponseEntity.ok(categoryService.findByName(name));
  }

  @PostMapping
  public ResponseEntity<CategoryDTO> create(@Valid @RequestBody CategoryDTO categoryDto) {
    CategoryDTO newCategory = categoryService.create(categoryDto);

    return ResponseEntity.created(URI.create("/api/category" + categoryDto.getId()))
        .body(newCategory);
  }

  @PutMapping("/{id}")
  public ResponseEntity<CategoryDTO> update(@PathVariable Long id,
      @Valid @RequestBody CategoryDTO categoryDto) {
    return ResponseEntity.ok(categoryService.update(id, categoryDto));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<CategoryDTO> delete(@PathVariable Long id) {
    return ResponseEntity.ok(categoryService.delete(id));
  }
}
