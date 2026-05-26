package com.example.store_clothers.dto.booking;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponseDto implements Serializable {

    /** ID сущности */
    protected UUID id;

    /** Дата и время начала бронирования */
    private LocalDateTime startTime;

    /** Дата и время окончания бронирования */
    private LocalDateTime endTime;

    /** Статус бронирования */
    private String status;

    /** ID пользователя */
    private UUID userId;

    /** Имя пользователя */
    private String userName;

    /** ID переговорной комнаты */
    private UUID meetingRoomId;

    /** Название переговорной комнаты */
    private String meetingRoomName;
}
