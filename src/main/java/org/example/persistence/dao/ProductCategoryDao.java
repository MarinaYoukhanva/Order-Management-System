package org.example.persistence.dao;

import org.example.persistence.entity.ProductCategory;
import org.hibernate.Session;

import java.util.List;
import java.util.Optional;

public interface ProductCategoryDao {
    ProductCategory save(ProductCategory productCategory, Session session);

    Optional<ProductCategory> findById(Long id, Session session);

    List<ProductCategory> findAll(Session session);

    int delete(Long id, Session session);
}
