
package com.business.project.repository.imple;
import com.business.project.entity.CustomerEntity;
import com.business.project.repository.CustomerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import java.util.List;

@Repository
public class CustomerRepoImple implements CustomerRepo {

    @Autowired
    private EntityManagerFactory factory;

    @Override
    public boolean existsByEmail(String email) {
        EntityManager em = factory.createEntityManager();
        try {
            Long count = em.createNamedQuery("CustomerEntity.existsByEmail", Long.class)
                    .setParameter("email", email)
                    .getSingleResult();
            return count > 0;
        } finally {
            em.close();
        }
    }

    @Override
    public boolean existsByPhone(String phone) {
        EntityManager em = factory.createEntityManager();
        try {
            Long count = em.createNamedQuery("CustomerEntity.existsByPhone", Long.class)
                    .setParameter("phone", phone)
                    .getSingleResult();
            return count > 0;
        } finally {
            em.close();
        }
    }

    @Override
    public boolean existsByGst(String gst) {
        EntityManager em = factory.createEntityManager();
        try {
            Long count = em.createNamedQuery("CustomerEntity.existsByGst", Long.class)
                    .setParameter("gst", gst)
                    .getSingleResult();
            return count > 0;
        } finally {
            em.close();
        }
    }

    @Override
    public boolean existsByName(String customerName) {
        EntityManager em = factory.createEntityManager();
        try {
            Long count = em.createNamedQuery("CustomerEntity.existsByName", Long.class)
                    .setParameter("customerName", customerName)
                    .getSingleResult();
            return count > 0;
        } finally {
            em.close();
        }
    }

    @Override
    public boolean existsByNameAndType(String customerName, String customerType) {
        EntityManager em = factory.createEntityManager();
        try {
            Long count = em.createNamedQuery("CustomerEntity.existsByNameAndType", Long.class)
                    .setParameter("customerName", customerName)
                    .setParameter("customerType", customerType)
                    .getSingleResult();
            return count > 0;
        } finally {
            em.close();
        }
    }


    @Override
    public CustomerEntity save(CustomerEntity entity) {
        EntityManager em = factory.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(entity);
            tx.commit();
            return entity;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public List<CustomerEntity> findAll() {
        EntityManager em = factory.createEntityManager();
        try {
            return em.createQuery("FROM CustomerEntity", CustomerEntity.class).getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public CustomerEntity getById(Long id) {
        EntityManager em = factory.createEntityManager();
        try {
            return em.find(CustomerEntity.class, id);
        } finally {
            em.close();
        }
    }

    @Override
    public boolean deleteById(Long id) {
        EntityManager em = factory.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            CustomerEntity entity = em.find(CustomerEntity.class, id);
            if (entity != null) em.remove(entity);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }

    @Override
    public List<CustomerEntity> findByType(String type) {
        EntityManager em = factory.createEntityManager();
        try {
            return em.createQuery("SELECT c FROM CustomerEntity c WHERE c.customerType = :type", CustomerEntity.class)
                    .setParameter("type", type)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}
