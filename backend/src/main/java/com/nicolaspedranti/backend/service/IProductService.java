package com.nicolaspedranti.backend.service;

import java.util.List;
import com.nicolaspedranti.backend.dto.ProductDTO;

public interface IProductService {
  List<ProductDTO> findAll();

  List<ProductDTO> findAllDeleted();

  ProductDTO findById(Long id);

  ProductDTO findByName(String name);

  ProductDTO create(ProductDTO product);

  ProductDTO update(Long id, ProductDTO productDTO);

  ProductDTO delete(Long id);
}
