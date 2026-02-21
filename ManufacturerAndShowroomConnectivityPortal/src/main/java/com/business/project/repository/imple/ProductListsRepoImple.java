package com.business.project.repository.imple;

import com.business.project.dto.ProductListDto;
import com.business.project.entity.CustomerEntity;
import com.business.project.entity.ProductListEntity;
import com.business.project.repository.ProductListRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import java.util.Collections;
import java.util.List;

@Repository
public class ProductListsRepoImple implements ProductListRepo {
    @Autowired
    private EntityManagerFactory entityManagerFactory;

    @Override
    public void saveProducts(ProductListEntity product) {
        EntityManager entityManager = null;
        EntityTransaction entityTransaction = null;

        try {
            entityManager = entityManagerFactory.createEntityManager();
            entityTransaction = entityManager.getTransaction();
            entityTransaction.begin();
            entityManager.persist(product);
            entityTransaction.commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public ProductListEntity getById(Long id) {
        EntityManager em = entityManagerFactory.createEntityManager();
        try {
            return em.find(ProductListEntity.class, id);
        } finally {
            em.close();
        }    }

    @Override
    public List<ProductListEntity> findAllProductNames() {
        EntityManager em = null;
        try {
            em = entityManagerFactory.createEntityManager();
            return em.createQuery("FROM ProductListEntity", ProductListEntity.class).getResultList();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            if (em != null) em.close();
        }
    }

    @Override
    public boolean existsByProductName(String productName) {
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        Long count = entityManager.createQuery(
                        "SELECT COUNT(p) FROM ProductListEntity p WHERE p.productName = :name",
                        Long.class
                )
                .setParameter("name", productName)
                .getSingleResult();

        return count > 0;
    }
}
