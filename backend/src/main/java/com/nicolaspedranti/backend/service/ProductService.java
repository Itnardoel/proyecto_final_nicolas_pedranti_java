package com.nicolaspedranti.backend.service;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.stereotype.Service;
import com.nicolaspedranti.backend.dto.ProductDTO;
import com.nicolaspedranti.backend.exception.BadRequestException;
import com.nicolaspedranti.backend.exception.NotFoundException;
import com.nicolaspedranti.backend.mapper.Mapper;
import com.nicolaspedranti.backend.model.Product;
import com.nicolaspedranti.backend.repository.ProductRepository;

@Service
public class ProductService implements IProductService {

  private final ProductRepository repository;

  public ProductService(ProductRepository repository) {
    this.repository = repository;
  }

  private Product findActiveProductOrThrow(Long id) {
    return repository.findByIdAndActiveTrue(id)
        .orElseThrow(() -> new NotFoundException("Product not found with id " + id));
  }

  @Override
  public List<ProductDTO> findAll() {
    return repository.findAllByActiveTrue().stream().map(Mapper::toDto).toList();
  }

  @Override
  public List<ProductDTO> findAllDeleted() {
    return repository.findAllByActiveFalse().stream().map(Mapper::toDto).toList();
  }

  @Override
  public ProductDTO findById(Long id) {
    return Mapper.toDto(findActiveProductOrThrow(id));
  }

  @Override
  public ProductDTO findByName(String name) {
    String normalized = name.trim().toLowerCase();

    return Mapper.toDto(repository.findByNameContainingIgnoreCaseAndActiveTrue(normalized)
        .orElseThrow(() -> new NotFoundException("Product not found with name " + name)));
  }

  @Override
  public ProductDTO create(ProductDTO productDto) {
    if (repository.existsByNameAndActiveTrue(productDto.getName())) {
      throw new BadRequestException("A product with that name already exists");
    }

    Product product =
        Product.builder().name(productDto.getName()).price(productDto.getPrice()).build();

    return Mapper.toDto(repository.save(product));
  }

  @Override
  public ProductDTO update(Long id, ProductDTO productDTO) {
    Product product = findActiveProductOrThrow(id);

    if (!product.getName().equals(productDTO.getName())
        && repository.existsByNameAndActiveTrue(productDTO.getName())) {
      throw new BadRequestException(
          "A product with name " + productDTO.getName() + " already exists");
    }

    product.setName(productDTO.getName());
    product.setPrice(productDTO.getPrice());

    return Mapper.toDto(repository.save(product));
  }

  @Override
  public ProductDTO delete(Long id) {
    Product product = findActiveProductOrThrow(id);

    product.setDeletedAt(LocalDateTime.now());
    product.setActive(false);

    return Mapper.toDto(repository.save(product));
  }
}
