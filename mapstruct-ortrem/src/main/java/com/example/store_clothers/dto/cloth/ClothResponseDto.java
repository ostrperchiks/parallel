package com.example.store_clothers.dto.cloth;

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
public class ClothResponseDto implements Serializable {

    /** ID сущности */
    protected UUID id;

    /** Наименование */
    private String name;

    private String compositeName;

    /** Размеры */
    private String size; //enum размеров

    /** Тип */
    private String type; //enum м/ж/уни
}
