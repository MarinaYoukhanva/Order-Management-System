package org.example.persistence.dao;

import org.example.persistence.entity.ProductWarehouse;
import org.hibernate.Session;

import java.util.List;
import java.util.Optional;

public interface ProductWarehouseDao {
    ProductWarehouse save(ProductWarehouse productWarehouse, Session session);

    Optional<ProductWarehouse> findById(Long id, Session session);

    List<ProductWarehouse> findAll(Session session);

    List<ProductWarehouse> findByProductId(Long productId, Session session);

    int delete(Long id, Session session);
}
