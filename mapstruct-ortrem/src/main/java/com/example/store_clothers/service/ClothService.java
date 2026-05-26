package com.example.store_clothers.service;

import com.example.store_clothers.dto.cloth.ClothDto;
import com.example.store_clothers.dto.cloth.ClothResponseDto;

import java.util.List;
import java.util.UUID;

public interface ClothService {

    List<ClothResponseDto> getClothList();

    ClothResponseDto getCloth(UUID id);

    UUID createCloth(ClothDto dto);

    ClothResponseDto updateCloth(UUID id, ClothDto dto);

    UUID deleteCloth(UUID id);
}
