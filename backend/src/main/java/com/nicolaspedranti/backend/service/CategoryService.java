package com.nicolaspedranti.backend.service;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import com.nicolaspedranti.backend.dto.CategoryDTO;
import com.nicolaspedranti.backend.exception.BadRequestException;
import com.nicolaspedranti.backend.exception.ConflictException;
import com.nicolaspedranti.backend.exception.NotFoundException;
import com.nicolaspedranti.backend.mapper.Mapper;
import com.nicolaspedranti.backend.model.Category;
import com.nicolaspedranti.backend.repository.CategoryRepository;
import com.nicolaspedranti.backend.repository.ProductRepository;

@Service
public class CategoryService implements ICategoryService {

  final private CategoryRepository categoryRepository;
  final private ProductRepository productRepository;

  public CategoryService(CategoryRepository categoryRepository,
      ProductRepository productRepository) {
    this.categoryRepository = categoryRepository;
    this.productRepository = productRepository;
  }

  private Category findActiveCategoryOrThrow(Long id) {
    return categoryRepository.findByIdAndActiveTrue(id)
        .orElseThrow(() -> new NotFoundException("Category not found with id " + id));
  }

  @Override
  public List<CategoryDTO> findAll() {
    return categoryRepository.findAllByActiveTrue().stream().map(Mapper::toDto).toList();
  }

  @Override
  public List<CategoryDTO> findAllDeleted() {
    return categoryRepository.findAllByActiveFalse().stream().map(Mapper::toDto).toList();
  }

  @Override
  public CategoryDTO findById(Long id) {
    return Mapper.toDto(findActiveCategoryOrThrow(id));
  }

  @Override
  public CategoryDTO findByName(String name) {
    return Mapper.toDto(categoryRepository.findByNameContainingIgnoreCaseAndActiveTrue(name)
        .orElseThrow(() -> new NotFoundException("Category not found with name: " + name)));
  }

  @Override
  public CategoryDTO create(CategoryDTO categoryDto) {
    if (categoryRepository.existsByNameAndActiveTrue(categoryDto.getName()))
      throw new BadRequestException("A category with that name already exists");

    Category category = Category.builder().name(categoryDto.getName()).build();

    return Mapper.toDto(categoryRepository.save(category));
  }

  @Override
  public CategoryDTO update(Long id, CategoryDTO categoryDto) {
    Category category = findActiveCategoryOrThrow(id);

    if (!category.getName().equals(categoryDto.getName())
        && categoryRepository.existsByNameAndActiveTrue(categoryDto.getName())) {
      throw new BadRequestException(
          "A category with name " + categoryDto.getName() + " already exists");
    }

    category.setName(categoryDto.getName());

    return Mapper.toDto(categoryRepository.save(category));
  }

  @Override
  public CategoryDTO delete(Long id) {
    Category category = findActiveCategoryOrThrow(id);

    boolean hasProducts = productRepository.existsByCategoryIdAndActiveTrue(id);

    if (hasProducts) {
      throw new ConflictException("Cannot delete category because it has associated products");
    }

    category.setDeletedAt(LocalDateTime.now());
    category.setActive(false);

    return Mapper.toDto(categoryRepository.save(category));
  }
}
