package com.example.store_clothers.mapper;

import com.example.store_clothers.domain.entity.Cloth;
import com.example.store_clothers.dto.cloth.ClothDto;
import com.example.store_clothers.dto.cloth.ClothResponseDto;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-05-26T11:19:24+0800",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-9.3.1.jar, environment: Java 25.0.2 (Microsoft)"
)
@Component
public class ClothMapperImpl implements ClothMapper {

    @Override
    public ClothResponseDto toDto(Cloth entity) {
        if ( entity == null ) {
            return null;
        }

        ClothResponseDto.ClothResponseDtoBuilder clothResponseDto = ClothResponseDto.builder();

        if ( entity != null ) {
            clothResponseDto.compositeName( getFullName( entity ) );
        }
        if ( entity.getId() != null ) {
            clothResponseDto.id( entity.getId() );
        }
        if ( entity.getName() != null ) {
            clothResponseDto.name( entity.getName() );
        }
        if ( entity.getSize() != null ) {
            clothResponseDto.size( entity.getSize() );
        }
        if ( entity.getType() != null ) {
            clothResponseDto.type( entity.getType() );
        }

        return clothResponseDto.build();
    }

    @Override
    public Cloth toEntity(ClothDto dto) {
        if ( dto == null ) {
            return null;
        }

        Cloth.ClothBuilder cloth = Cloth.builder();

        if ( dto.getName() != null ) {
            cloth.name( dto.getName() );
        }
        if ( dto.getSize() != null ) {
            cloth.size( dto.getSize() );
        }
        if ( dto.getType() != null ) {
            cloth.type( dto.getType() );
        }

        return cloth.build();
    }

    @Override
    public void updateEntity(Cloth cloth, ClothDto dto) {
        if ( dto == null ) {
            return;
        }

        if ( dto.getName() != null ) {
            cloth.setName( dto.getName() );
        }
        if ( dto.getSize() != null ) {
            cloth.setSize( dto.getSize() );
        }
        if ( dto.getType() != null ) {
            cloth.setType( dto.getType() );
        }
    }
}
