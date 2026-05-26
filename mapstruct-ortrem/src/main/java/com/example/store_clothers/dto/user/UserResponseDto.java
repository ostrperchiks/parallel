package com.example.store_clothers.dto.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserResponseDto implements Serializable {

    /** ID сущности */
    protected UUID id;

    /** Имя пользователя */
    private String name;

    /** Email */
    private String email;

    /** Роль пользователя (EMPLOYEE, ADMIN) */
    private String role;
}
