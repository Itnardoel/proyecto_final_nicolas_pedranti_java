package com.nicolaspedranti.backend.mapper;

import com.nicolaspedranti.backend.dto.ProductDTO;
import com.nicolaspedranti.backend.model.Product;

public class Mapper {
  public static ProductDTO toDto(Product product) {
    if (product == null)
      return null;

    return ProductDTO.builder().id(product.getId()).name(product.getName())
        .price(product.getPrice()).active(product.getActive()).build();
  };
}
