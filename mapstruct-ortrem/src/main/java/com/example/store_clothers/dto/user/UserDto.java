package com.example.store_clothers.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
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
public class UserDto implements Serializable {

    /** ID сущности */
    private UUID id;

    /** Имя пользователя */
    @NotBlank(message = "Поле name не должно быть пустым!")
    private String name;

    /** Email */
    @NotBlank(message = "Поле email не должно быть пустым!")
    @Email(message = "Некорректный формат email")
    private String email;

    /** Роль пользователя (EMPLOYEE, ADMIN) */
    @NotBlank(message = "Поле role не должно быть пустым!")
    private String role;

    /** Пароль */
    @NotBlank(message = "Поле password не должно быть пустым!")
    private String password;
}
