package org.example.core.services.impl;

import jakarta.persistence.EntityNotFoundException;
import org.example.core.services.ProductCategoryService;
import org.example.persistence.dao.ProductCategoryDao;
import org.example.persistence.entity.ProductCategory;
import org.example.util.HibernateUtil;
import org.hibernate.Session;

import java.util.List;

public class ProductCategoryServiceImpl implements ProductCategoryService {

    private final ProductCategoryDao productCategoryDao;

    public ProductCategoryServiceImpl(ProductCategoryDao productCategoryDao) {
        this.productCategoryDao = productCategoryDao;
    }

    @Override
    public ProductCategory save(ProductCategory productCategory) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            try {
                ProductCategory res = productCategoryDao.save(productCategory, session);
                session.getTransaction().commit();
                return res;
            } catch (Exception e) {
                session.getTransaction().rollback();
                throw e;
            }
        }
    }

    @Override
    public ProductCategory update(ProductCategory productCategory) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            productCategoryDao.findById(productCategory.getId(), session)
                    .orElseThrow(() -> new EntityNotFoundException("ProductCategory not found"));
            try {
                ProductCategory res = productCategoryDao.save(productCategory, session);
                session.getTransaction().commit();
                return res;
            } catch (Exception e) {
                session.getTransaction().rollback();
                throw e;
            }
        }
    }

    @Override
    public ProductCategory findById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return productCategoryDao.findById(id, session)
                    .orElseThrow(() -> new EntityNotFoundException("ProductCategory not found"));
        }
    }

    @Override
    public List<ProductCategory> findAll() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return productCategoryDao.findAll(session);
        }
    }

    @Override
    public void deleteById(Long id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            session.beginTransaction();
            try {
                int affectedRows = productCategoryDao.delete(id, session);
                if (affectedRows == 0)
                    throw new EntityNotFoundException("ProductCategory not found");
                session.getTransaction().commit();
            }catch (Exception e) {
                session.getTransaction().rollback();
                throw e;
            }
        }
    }
}
