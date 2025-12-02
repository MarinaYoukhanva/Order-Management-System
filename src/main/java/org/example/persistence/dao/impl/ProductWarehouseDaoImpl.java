package org.example.persistence.dao.impl;

import org.example.persistence.dao.ProductWarehouseDao;
import org.example.persistence.entity.ProductWarehouse;
import org.hibernate.Session;

import java.util.List;
import java.util.Optional;

public class ProductWarehouseDaoImpl implements ProductWarehouseDao {

    @Override
    public ProductWarehouse save(ProductWarehouse productWarehouse, Session session) {
        session.persist(productWarehouse);
        return productWarehouse;
    }

    @Override
    public Optional<ProductWarehouse> findById(Long id, Session session) {
        return session.byId(ProductWarehouse.class).loadOptional(id);
    }

    @Override
    public List<ProductWarehouse> findAll(Session session) {
        return session.createQuery("from ProductWarehouse", ProductWarehouse.class)
                .list();
    }

    @Override
    public List<ProductWarehouse> findByProductId(Long productId, Session session) {
        return session.createQuery(
                        "select pw from ProductWarehouse pw where pw.product.id = :productId",
                        ProductWarehouse.class)
                .setParameter("productId", productId)
                .list();
    }

    @Override
    public int delete(Long id, Session session) {
        return session.createMutationQuery("delete from ProductWarehouse pw where pw.id = :id")
                .setParameter("id", id)
                .executeUpdate();
    }
}
