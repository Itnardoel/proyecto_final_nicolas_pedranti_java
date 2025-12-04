package com.nicolaspedranti.backend.service;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import com.nicolaspedranti.backend.dto.ProductDTO;
import com.nicolaspedranti.backend.exception.BadRequestException;
import com.nicolaspedranti.backend.exception.NotFoundException;
import com.nicolaspedranti.backend.mapper.Mapper;
import com.nicolaspedranti.backend.model.Category;
import com.nicolaspedranti.backend.model.Product;
import com.nicolaspedranti.backend.repository.CategoryRepository;
import com.nicolaspedranti.backend.repository.ProductRepository;

@Service
public class ProductService implements IProductService {

  private final ProductRepository productRepository;
  private final CategoryRepository categoryRepository;

  public ProductService(ProductRepository productRepository,
      CategoryRepository categoryRepository) {
    this.productRepository = productRepository;
    this.categoryRepository = categoryRepository;
  }

  private Product findActiveProductOrThrow(Long id) {
    return productRepository.findByIdAndActiveTrue(id)
        .orElseThrow(() -> new NotFoundException("Product not found with id " + id));
  }

  private Category findActiveCategoryOrThrow(String name) {
    return categoryRepository.findByNameContainingIgnoreCaseAndActiveTrue(name)
        .orElseThrow(() -> new NotFoundException("Category not found with name " + name));
  }

  @Override
  public List<ProductDTO> findAll() {
    return productRepository.findAllByActiveTrue().stream().map(Mapper::toDto).toList();
  }

  @Override
  public List<ProductDTO> findAllDeleted() {
    return productRepository.findAllByActiveFalse().stream().map(Mapper::toDto).toList();
  }

  @Override
  public ProductDTO findById(Long id) {
    return Mapper.toDto(findActiveProductOrThrow(id));
  }

  @Override
  public ProductDTO findByName(String name) {
    return Mapper.toDto(productRepository.findByNameContainingIgnoreCaseAndActiveTrue(name)
        .orElseThrow(() -> new NotFoundException("Product not found with name " + name)));
  }

  @Override
  public ProductDTO create(ProductDTO productDto) {
    if (productRepository.existsByNameAndActiveTrue(productDto.getName())) {
      throw new BadRequestException("A product with that name already exists");
    }

    Category category = findActiveCategoryOrThrow(productDto.getCategoryName());

    Product product = Product.builder().name(productDto.getName()).price(productDto.getPrice())
        .category(category).build();

    return Mapper.toDto(productRepository.save(product));
  }

  @Override
  public ProductDTO update(Long id, ProductDTO productDto) {
    Product product = findActiveProductOrThrow(id);

    if (!product.getName().equals(productDto.getName())
        && productRepository.existsByNameAndActiveTrue(productDto.getName())) {
      throw new BadRequestException(
          "A product with name " + productDto.getName() + " already exists");
    }

    Category category = findActiveCategoryOrThrow(productDto.getCategoryName());

    product.setName(productDto.getName());
    product.setPrice(productDto.getPrice());
    product.setCategory(category);

    return Mapper.toDto(productRepository.save(product));
  }

  @Override
  public ProductDTO delete(Long id) {
    Product product = findActiveProductOrThrow(id);

    product.setDeletedAt(LocalDateTime.now());
    product.setActive(false);

    return Mapper.toDto(productRepository.save(product));
  }
}
