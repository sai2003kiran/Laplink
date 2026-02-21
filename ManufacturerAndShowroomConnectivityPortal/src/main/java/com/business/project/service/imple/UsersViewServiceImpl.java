package com.business.project.service.imple;

import com.business.project.dto.RegistrationDto;
import com.business.project.entity.RegistrationEntity;
import com.business.project.entity.UserEntity;
import com.business.project.repository.UsersViewRepo;
import com.business.project.service.UsersViewService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;


@Service
public class UsersViewServiceImpl implements UsersViewService {

    @Autowired
    private UsersViewRepo repo;

    @Autowired
    private UsersViewRepo userRepo;

    @Autowired
    private BCryptPasswordEncoder bCryptPasswordEncoder;

    @Override
    public List<RegistrationDto> fetchAllUsers() {
        List<RegistrationEntity> entities = repo.getAllUsers();
        List<RegistrationDto> dtos = new ArrayList<>();

        entities.forEach(entity -> {
            RegistrationDto dto = new RegistrationDto();
            BeanUtils.copyProperties(entity, dto);
            dtos.add(dto);
        });
        return dtos;
    }

    @Override
    public RegistrationDto fetchUserById(Long id) {
        RegistrationEntity entity = repo.getUserById(id);
        RegistrationDto dto = new RegistrationDto();
        BeanUtils.copyProperties(entity, dto);
        return dto;
    }

    @Override
    public void updateUser(RegistrationDto dto) {
        RegistrationEntity entity = repo.getUserById(dto.getId());
        if (entity == null) {
            throw new RuntimeException("User not found with ID: " + dto.getId());
        }
        BeanUtils.copyProperties(dto, entity);
        if (StringUtils.hasText(dto.getPassword())) {
            String encoded = bCryptPasswordEncoder.encode(dto.getPassword());
            entity.setPassword(encoded);
            userRepo.saveOrUpdate(entity);
        }
        // If no password provided, do nothing (preserve existing password and other fields).
        userRepo.saveOrUpdate(entity);
    }

    @Override
    public boolean deleteUserById(Long id) {
        return repo.deleteUser(id);
    }
}
