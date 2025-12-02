package org.example.persistence.dao.impl;

import org.example.persistence.dao.ProductCategoryDao;
import org.example.persistence.entity.ProductCategory;
import org.hibernate.Session;

import java.util.List;
import java.util.Optional;

public class ProductCategoryDaoImpl implements ProductCategoryDao {

    @Override
    public ProductCategory save(ProductCategory productCategory, Session session) {
        session.persist(productCategory);
        return productCategory;
    }

    @Override
    public Optional<ProductCategory> findById(Long id, Session session) {
        return session.byId(ProductCategory.class).loadOptional(id);
    }

    @Override
    public List<ProductCategory> findAll(Session session) {
        return session.createQuery("from ProductCategory", ProductCategory.class)
                .list();
    }

    @Override
    public int delete(Long id, Session session) {
        return session.createMutationQuery("delete from ProductCategory pc where pc.id = :id")
                .setParameter("id", id)
                .executeUpdate();
    }
}
