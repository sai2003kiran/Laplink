package com.business.project.repository.imple;

import com.business.project.entity.PurchaseOrderEntity;
import com.business.project.repository.PurchaseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import java.util.Collections;
import java.util.List;

@Repository
public class PurchaseRepoImpl implements PurchaseRepo {
    @Autowired
    private EntityManagerFactory entityManagerFactory;

    @Override
    public boolean save(PurchaseOrderEntity entity) {

        EntityManager em = null;
        EntityTransaction tx = null;

        try {
            em = entityManagerFactory.createEntityManager();
            tx = em.getTransaction();
            tx.begin();
            em.persist(entity);
            tx.commit();
            return true;

        } catch (Exception e) {
            e.printStackTrace();
            if (tx != null) tx.rollback();
            return false;

        } finally {
            if (em != null) em.close();
        }
    }

    @Override
    public List<PurchaseOrderEntity> findAll() {
        EntityManager em = null;
        try {
            em = entityManagerFactory.createEntityManager();
            return em.createQuery("SELECT p FROM PurchaseOrderEntity p", PurchaseOrderEntity.class)
                    .getResultList();

        } catch (Exception e) {
            e.printStackTrace();
            return Collections.emptyList();

        } finally {
            if (em != null) em.close();
        }
    }

    @Override
    public List<PurchaseOrderEntity> findPendingOrders() {
        EntityManager em = entityManagerFactory.createEntityManager();
        try {
            return em.createNamedQuery("PurchaseOrderEntity.findPendingOrders", PurchaseOrderEntity.class)
                    .getResultList();
        } finally {
            em.close();
        }
    }

    @Override
    public boolean markAsApproved(long id) {
        EntityManager em = entityManagerFactory.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            int updated = em.createNamedQuery("PurchaseOrderEntity.markAsApproved")
                    .setParameter("id", id)
                    .executeUpdate();
            tx.commit();
            return updated > 0;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }

    @Override
    public boolean markAsRejected(long id) {
        EntityManager em = entityManagerFactory.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            int updated = em.createNamedQuery("PurchaseOrderEntity.markAsRejected")
                    .setParameter("id", id)
                    .executeUpdate();
            tx.commit();
            return updated > 0;
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            e.printStackTrace();
            return false;
        } finally {
            em.close();
        }
    }

    @Override
    public PurchaseOrderEntity findById(long id) {
        EntityManager em = entityManagerFactory.createEntityManager();
        try {
            return em.find(PurchaseOrderEntity.class, id);
        }finally {
            em.close();

        }
    }
}
