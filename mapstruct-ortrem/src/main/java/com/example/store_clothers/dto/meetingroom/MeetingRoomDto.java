package com.example.store_clothers.dto.meetingroom;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class MeetingRoomDto implements Serializable {

    /** ID сущности */
    private UUID id;

    /** Название переговорной комнаты */
    @NotBlank(message = "Поле name не должно быть пустым!")
    private String name;

    /** Вместимость (количество человек) */
    @NotNull(message = "Поле capacity не должно быть пустым!")
    private Integer capacity;

    /** Описание */
    private String description;

    /** Активна ли комната */
    @NotNull(message = "Поле isActive не должно быть пустым!")
    private Boolean isActive;
}
