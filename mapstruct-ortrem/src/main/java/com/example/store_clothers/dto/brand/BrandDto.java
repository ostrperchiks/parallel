package com.example.store_clothers.dto.brand;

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
public class BrandDto implements Serializable {

    /** ID сущности */
    private UUID id;

    /** Наименование */
    @NotBlank(message = "Поле name не должно быть пустым!")
    private String name;
}
