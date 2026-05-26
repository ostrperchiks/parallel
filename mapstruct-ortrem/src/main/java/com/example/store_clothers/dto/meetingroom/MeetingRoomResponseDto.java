package com.example.store_clothers.dto.meetingroom;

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
public class MeetingRoomResponseDto implements Serializable {

    /** ID сущности */
    protected UUID id;

    /** Название переговорной комнаты */
    private String name;

    /** Вместимость (количество человек) */
    private Integer capacity;

    /** Описание */
    private String description;

    /** Активна ли комната */
    private Boolean isActive;
}
