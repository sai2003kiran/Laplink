package com.business.project.entity;

import com.business.project.enums.Gender;
import com.business.project.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import javax.persistence.*;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "registration_info")
@NamedQuery(
        name = "existsByEmailOrPhone",
        query = "SELECT COUNT(r) FROM RegistrationEntity r WHERE r.email = :email OR r.phoneNumber = :phone"
)
@NamedQuery(
        name = "findByEmailOrPhone",
        query = "FROM RegistrationEntity r WHERE r.email = :email OR r.phoneNumber = :phone"
)
public class RegistrationEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "frist_name")
    private String fristName;
    @Column(name = "last_name")
    private String lastName;
    private String email;
    @Column(name = "phone_number")
    private String phoneNumber;
    private String password;
    @Column(name = "role")
    @Enumerated(EnumType.STRING)
    private Role role;
    @Column(name = "gender")
    @Enumerated(EnumType.STRING)
    private Gender gender;
    @Column(name = "failed_attempts")
    private Integer failedAttempts;
    @Column(name = "lock_time")
    private LocalDateTime lockTime;
    private String otp;
    @Column(name ="userImageName")
    private String userImageName;
}

