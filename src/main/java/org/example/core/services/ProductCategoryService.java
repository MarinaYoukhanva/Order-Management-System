package org.example.core.services;

import org.example.persistence.entity.ProductCategory;

import java.util.List;

public interface ProductCategoryService {
    ProductCategory save(ProductCategory productCategory);

    ProductCategory update(ProductCategory productCategory);

    ProductCategory findById(Long id);

    List<ProductCategory> findAll();

    void deleteById(Long id);
}
