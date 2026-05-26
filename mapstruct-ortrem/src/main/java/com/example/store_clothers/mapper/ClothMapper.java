package com.example.store_clothers.mapper;


import com.example.store_clothers.domain.entity.Cloth;
import com.example.store_clothers.dto.cloth.ClothDto;
import com.example.store_clothers.dto.cloth.ClothResponseDto;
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
        imports = {},
        uses = {})
public interface ClothMapper {

    @Mapping(target = "compositeName", source = "entity", qualifiedByName = "fullName")
    ClothResponseDto toDto(Cloth entity);

    @Mapping(target = "id", ignore = true)
    Cloth toEntity(ClothDto dto);

    @Mapping(target = "id", ignore = true)
    void updateEntity(@MappingTarget Cloth cloth, ClothDto dto);

    @Named("fullName")
    default String getFullName(Cloth entity) {
        return String.format("%s %s %s", entity.getType(), entity.getName(), entity.getSize());
    }
}
