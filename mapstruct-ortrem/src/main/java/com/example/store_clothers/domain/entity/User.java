package com.example.store_clothers.domain.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "User")
@Table(name = "\"USER\"", schema = "public")
public class User {

    /** ID сущности */
    @Id
    @Column(name = "ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    protected UUID id;

    /** Имя пользователя */
    @Column(name = "NAME", nullable = false)
    private String name;

    /** Email */
    @Column(name = "EMAIL", nullable = false, unique = true)
    private String email;

    /** Роль пользователя (EMPLOYEE, ADMIN) */
    @Column(name = "ROLE", nullable = false)
    private String role;

    /** Пароль */
    @Column(name = "PASSWORD", nullable = false)
    private String password;
}
