package com.business.project.repository.imple;

import com.business.project.entity.RegistrationEntity;
import com.business.project.repository.RegistrationRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Query;


@Repository
public class RegistrationRepoImple implements RegistrationRepo {
    @Autowired
    private EntityManagerFactory entityManagerFactory;
    @Override
    public boolean save(RegistrationEntity registrationEntity) {
        EntityManager entityManager = null;
        EntityTransaction entityTransaction = null;
        try {
            entityManager=entityManagerFactory.createEntityManager();
            entityTransaction=entityManager.getTransaction();
            entityTransaction.begin();
            entityManager.persist(registrationEntity);
            entityTransaction.commit();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean existsByEmailOrPhone(String email, String phoneNumber) {
        EntityManager entityManager = null;
        try {
            entityManager = entityManagerFactory.createEntityManager();
            // ✅ Use the NamedQuery defined in the entity
            Query query = entityManager.createNamedQuery("existsByEmailOrPhone");
            query.setParameter("email", email);
            query.setParameter("phone", phoneNumber);
            Long count = (Long) query.getSingleResult();
            return count > 0;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            if (entityManager != null) {
                entityManager.close();
            }
        }
    }

    @Override
    public RegistrationEntity findByEmailOrPhone(String emailOrPhone) {
        EntityManager em = entityManagerFactory.createEntityManager();
        try {
            Query query = em.createNamedQuery("findByEmailOrPhone");
            query.setParameter("email", emailOrPhone);
            query.setParameter("phone", emailOrPhone);
            return (RegistrationEntity) query.getResultStream().findFirst().orElse(null);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        } finally {
            em.close();
        }
    }

    @Override
    public boolean updateUser(RegistrationEntity registrationEntity) {
        EntityManager em = null;
        EntityTransaction tx = null;
        try {
            em = entityManagerFactory.createEntityManager();
            tx = em.getTransaction();
            tx.begin();
            em.merge(registrationEntity);
            tx.commit();
            return true;
        } catch (Exception e) {
            if (tx != null && tx.isActive()) tx.rollback();
            e.printStackTrace();
            return false;
        } finally {
            if (em != null && em.isOpen()) em.close();
        }
    }


}
