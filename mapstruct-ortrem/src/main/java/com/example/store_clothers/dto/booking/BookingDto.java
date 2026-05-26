package com.example.store_clothers.dto.booking;

import jakarta.validation.constraints.NotNull;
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
public class BookingDto implements Serializable {

    /** ID сущности */
    private UUID id;

    /** Дата и время начала бронирования */
    @NotNull(message = "Поле startTime не должно быть пустым!")
    private LocalDateTime startTime;

    /** Дата и время окончания бронирования */
    @NotNull(message = "Поле endTime не должно быть пустым!")
    private LocalDateTime endTime;

    /** ID пользователя */
    @NotNull(message = "Поле userId не должно быть пустым!")
    private UUID userId;

    /** ID переговорной комнаты */
    @NotNull(message = "Поле meetingRoomId не должно быть пустым!")
    private UUID meetingRoomId;
}
