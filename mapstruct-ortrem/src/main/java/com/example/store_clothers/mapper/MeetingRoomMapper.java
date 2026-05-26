package com.example.store_clothers.mapper;


import com.example.store_clothers.domain.entity.MeetingRoom;
import com.example.store_clothers.dto.meetingroom.MeetingRoomDto;
import com.example.store_clothers.dto.meetingroom.MeetingRoomResponseDto;
import org.mapstruct.Builder;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValueCheckStrategy;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING,
        builder = @Builder(disableBuilder = false),
        injectionStrategy = InjectionStrategy.CONSTRUCTOR,
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        unmappedSourcePolicy = ReportingPolicy.IGNORE,
        typeConversionPolicy = ReportingPolicy.IGNORE,
        nullValueCheckStrategy = NullValueCheckStrategy.ALWAYS,
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
public interface MeetingRoomMapper {

    MeetingRoomResponseDto toDto(MeetingRoom entity);

    @Mapping(target = "id", ignore = true)
    MeetingRoom toEntity(MeetingRoomDto dto);

    @Mapping(target = "id", ignore = true)
    void updateEntity(@MappingTarget MeetingRoom meetingRoom, MeetingRoomDto dto);
}
