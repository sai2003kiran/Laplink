package com.business.project.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "admin_login_info")
@NamedQuery(
        name = "AdminEntity.checkTodayLogin",
        query = "FROM AdminEntity a WHERE a.emailOrPhoneNumber = :emailOrPhoneNumber AND a.loginDate = :today"
)

public class AdminEntity {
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
