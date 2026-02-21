package com.business.project.repository.imple;

import com.business.project.entity.RegistrationEntity;
import com.business.project.repository.UsersViewRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Query;
import java.util.ArrayList;
import java.util.List;

@Repository
public class UsersViewRepoImpl implements UsersViewRepo {

    @Autowired
    private EntityManagerFactory factory;

    @Override
    public List<RegistrationEntity> getAllUsers() {
        List<RegistrationEntity> users = new ArrayList<>();
        EntityManager manager = null;

        try {
            manager = factory.createEntityManager();
            Query query = manager.createQuery("SELECT u FROM RegistrationEntity u WHERE u.role = 'USER'");
            users = query.getResultList();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (manager != null) manager.close();
        }

        return users;
    }

    @Override
    public RegistrationEntity getUserById(Long id) {
        EntityManager manager = null;
        RegistrationEntity entity = null;

        try {
            manager = factory.createEntityManager();
            entity = manager.find(RegistrationEntity.class, id);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (manager != null) manager.close();
        }

        return entity;
    }

    @Override
    public boolean deleteUser(Long id) {
        EntityManager manager = null;
        boolean deleted = false;

        try {
            manager = factory.createEntityManager();
            manager.getTransaction().begin();
            RegistrationEntity entity = manager.find(RegistrationEntity.class, id);
            if (entity != null) {
                manager.remove(entity);
                deleted = true;
            }
            manager.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (manager != null) manager.close();
        }

        return deleted;
    }
    @Override
    public void saveOrUpdate(RegistrationEntity entity) {
        EntityManager manager = null;

        try {
            manager = factory.createEntityManager();
            manager.getTransaction().begin();
            if (entity.getId() != 0) {
                manager.merge(entity);  // ✅ update existing user
            } else {
                manager.persist(entity); // ✅ insert new user
            }
            manager.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (manager != null) manager.close();
        }
    }
}

