package com.example.store_clothers.domain.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "Brand")
@Table(name = "BRAND", schema = "public")
public class Brand {

    /** ID сущности */
    @Id
    @Column(name = "ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    protected UUID id;

    /** Наименование */
    @Column(name = "NAME", nullable = false)
    private String name;

    @CreatedDate
    @Column(name = "CREATED_TS")
    private LocalDate createdTs;

    @LastModifiedDate
    @Column(name = "UPDATED_TS")
    private LocalDate updatedTs;

    @Column(name = "DELETED_TS")
    private LocalDate deletedTs;

    @CreatedBy
    @Column(name = "CREATED_BY")
    private String createdBy;

    @LastModifiedBy
    @Column(name = "UPDATED_BY")
    private String updatedBy;

    @Column(name = "DELETED_BY")
    private String deletedBy;

    @Version
    @Column(name = "VERSION", nullable = false)
    private Integer version;
}
