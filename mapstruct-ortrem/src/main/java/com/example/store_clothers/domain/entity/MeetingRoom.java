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
@Entity(name = "MeetingRoom")
@Table(name = "MEETING_ROOM", schema = "public")
public class MeetingRoom {

    /** ID сущности */
    @Id
    @Column(name = "ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    protected UUID id;

    /** Название переговорной комнаты */
    @Column(name = "NAME", nullable = false)
    private String name;

    /** Вместимость (количество человек) */
    @Column(name = "CAPACITY", nullable = false)
    private Integer capacity;

    /** Описание */
    @Column(name = "DESCRIPTION", nullable = true)
    private String description;

    /** Активна ли комната */
    @Column(name = "IS_ACTIVE", nullable = false)
    private Boolean isActive;
}
