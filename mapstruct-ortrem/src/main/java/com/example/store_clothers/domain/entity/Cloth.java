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
@Entity(name = "Cloth")
@Table(name = "CLOTH", schema = "public")
public class Cloth {

    /** ID сущности */
    @Id
    @Column(name = "ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    protected UUID id;

    /** Наименование */
    @Column(name = "NAME", nullable = false)
    private String name;

    /** Размеры */
    @Column(name = "SIZE", nullable = false)
    private String size; //enum размеров

    /** Тип */
    @Column(name = "TYPE", nullable = false)
    private String type; //enum м/ж/уни

//    private Brand brand;
}
