package com.example.store_clothers.domain.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "Booking")
@Table(name = "BOOKING", schema = "public")
public class Booking {

    /** ID сущности */
    @Id
    @Column(name = "ID", nullable = false)
    @GeneratedValue(strategy = GenerationType.AUTO)
    protected UUID id;

    /** Дата и время начала бронирования */
    @Column(name = "START_TIME", nullable = false)
    private LocalDateTime startTime;

    /** Дата и время окончания бронирования */
    @Column(name = "END_TIME", nullable = false)
    private LocalDateTime endTime;

    /** Статус бронирования (PENDING, CONFIRMED, CANCELLED, COMPLETED) */
    @Column(name = "STATUS", nullable = false)
    private String status;

    /** Пользователь, сделавший бронирование */
    @ManyToOne
    @JoinColumn(name = "USER_ID", nullable = false)
    private User user;

    /** Переговорная комната */
    @ManyToOne
    @JoinColumn(name = "MEETING_ROOM_ID", nullable = false)
    private MeetingRoom meetingRoom;
}
