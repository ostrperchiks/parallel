package com.example.store_clothers.mapper;


import com.example.store_clothers.domain.entity.Booking;
import com.example.store_clothers.dto.booking.BookingDto;
import com.example.store_clothers.dto.booking.BookingResponseDto;
import org.mapstruct.Builder;
import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;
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
        nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE,
        uses = {UserMapper.class, MeetingRoomMapper.class})
public interface BookingMapper {

    @Mapping(target = "userId", source = "entity.user.id")
    @Mapping(target = "userName", source = "entity.user.name")
    @Mapping(target = "meetingRoomId", source = "entity.meetingRoom.id")
    @Mapping(target = "meetingRoomName", source = "entity.meetingRoom.name")
    BookingResponseDto toDto(Booking entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "meetingRoom", ignore = true)
    @Mapping(target = "status", ignore = true)
    Booking toEntity(BookingDto dto);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    @Mapping(target = "meetingRoom", ignore = true)
    @Mapping(target = "status", ignore = true)
    void updateEntity(@MappingTarget Booking booking, BookingDto dto);
}
