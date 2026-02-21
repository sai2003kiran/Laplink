package com.business.project.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "user_login_info")
@NamedQuery(
        name = "UserEntity.checkTodayLogin",
        query = "FROM UserEntity u WHERE u.emailOrPhoneNumber = :emailOrPhoneNumber AND u.loginDate = :today"
)
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "email_phonenumber")
    private String emailOrPhoneNumber;

    @Column(name = "password")
    private String password;

    @Column(name = "login_date")
    private LocalDate loginDate;

    @Column(name = "login_time")
    private LocalTime loginTime;
}
