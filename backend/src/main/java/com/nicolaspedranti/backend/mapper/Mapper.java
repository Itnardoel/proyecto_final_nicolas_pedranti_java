package com.nicolaspedranti.backend.mapper;

import com.nicolaspedranti.backend.dto.CategoryDTO;
import com.nicolaspedranti.backend.dto.ProductDTO;
import com.nicolaspedranti.backend.model.Category;
import com.nicolaspedranti.backend.model.Product;

public class Mapper {
  public static ProductDTO toDto(Product product) {
    if (product == null)
      return null;


    return ProductDTO.builder().id(product.getId()).name(product.getName())
        .price(product.getPrice()).categoryName(product.getCategory().getName())
        .active(product.getActive()).build();
  };

  public static CategoryDTO toDto(Category category) {
    if (category == null)
      return null;

    return CategoryDTO.builder().id(category.getId()).name(category.getName())
        .active(category.getActive()).build();
  }

}
