package com.business.project.repository.imple;

import com.business.project.entity.AdminEntity;
import com.business.project.entity.RegistrationEntity;
import com.business.project.entity.UserEntity;
import com.business.project.repository.LoginRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.*;

@Repository
public class LoginRepoImpl implements LoginRepo {

    @Autowired
    private EntityManagerFactory entityManagerFactory;

    @Override
    public RegistrationEntity findByEmailOrPhone(String emailOrPhone) {
        EntityManager em = entityManagerFactory.createEntityManager();
        try {
            Query query = em.createNamedQuery("findByEmailOrPhone");
            query.setParameter("email", emailOrPhone);
            query.setParameter("phone", emailOrPhone);
            return (RegistrationEntity) query.getResultStream().findFirst().orElse(null);
        } finally {
            em.close();
        }
    }

    @Override
    public boolean saveAdmin(AdminEntity adminEntity) {
        return saveLoginInfo(adminEntity, "AdminEntity.checkTodayLogin");
    }

    @Override
    public boolean saveUser(UserEntity userEntity) {
        return saveLoginInfo(userEntity, "UserEntity.checkTodayLogin");
    }

    // ✅ Generic method to save login info
    private <T> boolean saveLoginInfo(T entity, String namedQuery) {
        EntityManager em = null;
        EntityTransaction tx = null;

        try {
            em = entityManagerFactory.createEntityManager();
            tx = em.getTransaction();
            tx.begin();

            Query query = em.createNamedQuery(namedQuery);

            // Set parameters correctly
            if (entity instanceof AdminEntity) {
                AdminEntity admin = (AdminEntity) entity;
                query.setParameter("emailOrPhoneNumber", admin.getEmailOrPhoneNumber());
                query.setParameter("today", admin.getLoginDate());
            } else if (entity instanceof UserEntity) {
                UserEntity user = (UserEntity) entity;
                query.setParameter("emailOrPhoneNumber", user.getEmailOrPhoneNumber());
                query.setParameter("today", user.getLoginDate());
            }

            Object existing = query.getResultStream().findFirst().orElse(null);

            if (existing != null) {
                System.out.println("Login already exists today. Updating time...");
                if (entity instanceof AdminEntity) {
                    AdminEntity admin = (AdminEntity) entity;
                    AdminEntity existingAdmin = (AdminEntity) existing;
                    existingAdmin.setLoginTime(admin.getLoginTime());
                    em.merge(existingAdmin);
                } else if (entity instanceof UserEntity) {
                    UserEntity user = (UserEntity) entity;
                    UserEntity existingUser = (UserEntity) existing;
                    existingUser.setLoginTime(user.getLoginTime());
                    em.merge(existingUser);
                }
            } else {
                System.out.println("Inserting new login record...");
                em.persist(entity);
            }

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

    @Override
    public boolean updateUser(RegistrationEntity entity) {
        EntityManager em = null;
        EntityTransaction tx = null;

        try {
            em = entityManagerFactory.createEntityManager();
            tx = em.getTransaction();
            tx.begin();
            em.merge(entity);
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
