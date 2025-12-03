package com.nicolaspedranti.backend.controller;

import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.nicolaspedranti.backend.dto.ProductDTO;
import com.nicolaspedranti.backend.service.IProductService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/products")
public class ProductController {

  private final IProductService productService;

  public ProductController(IProductService productService) {
    this.productService = productService;
  }

  @GetMapping
  public ResponseEntity<List<ProductDTO>> findAll() {
    return ResponseEntity.ok(productService.findAll());
  }

  @GetMapping("/deleted")
  public ResponseEntity<List<ProductDTO>> findAllDeleted() {
    return ResponseEntity.ok(productService.findAllDeleted());
  }

  @GetMapping("/{id}")
  public ResponseEntity<ProductDTO> findById(@PathVariable Long id) {
    return ResponseEntity.ok(productService.findById(id));
  }

  @GetMapping("/search")
  public ResponseEntity<ProductDTO> findByName(@RequestParam String name) {
    return ResponseEntity.ok(productService.findByName(name));
  }

  @PostMapping
  public ResponseEntity<ProductDTO> create(@Valid @RequestBody ProductDTO productDTO) {
    ProductDTO newProduct = productService.create(productDTO);

    return ResponseEntity.created(URI.create("/api/products" + newProduct.getId()))
        .body(newProduct);
  }

  @PutMapping("/{id}")
  public ResponseEntity<ProductDTO> update(@PathVariable Long id,
      @Valid @RequestBody ProductDTO productDTO) {
    return ResponseEntity.ok(productService.update(id, productDTO));
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<ProductDTO> delete(@PathVariable Long id) {
    return ResponseEntity.ok(productService.delete(id));
  }
}
