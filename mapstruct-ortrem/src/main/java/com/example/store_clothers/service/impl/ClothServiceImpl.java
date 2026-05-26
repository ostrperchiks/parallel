package com.example.store_clothers.service.impl;

import com.example.store_clothers.domain.entity.Cloth;
import com.example.store_clothers.domain.repository.ClothRepository;
import com.example.store_clothers.dto.cloth.ClothDto;
import com.example.store_clothers.dto.cloth.ClothResponseDto;
import com.example.store_clothers.mapper.ClothMapper;
import com.example.store_clothers.service.ClothService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ClothServiceImpl implements ClothService {

    private final ClothRepository clothRepository;
    private final ClothMapper clothMapper;

    @Override
    public List<ClothResponseDto> getClothList() {
        return clothRepository.findAll().stream()
                .map(cloth -> clothMapper.toDto(cloth))
                .toList();
    }

    @Override
    public ClothResponseDto getCloth(UUID id) {
        return clothRepository.findById(id)
                .map(cloth -> clothMapper.toDto(cloth))
                .orElseThrow(() -> new RuntimeException("Объект равен null!"));
    }

    @Override
    public UUID createCloth(ClothDto dto) {
        return clothRepository.save(
                clothMapper.toEntity(dto)
        ).getId();
    }

    @Override
    public ClothResponseDto updateCloth(UUID id, ClothDto dto) {
        Cloth cloth = clothRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Объект равен null!"));

        clothMapper.updateEntity(cloth, dto);

        return clothMapper.toDto(clothRepository.save(cloth));
    }

    @Override
    public UUID deleteCloth(UUID id) {
        //hard-delete
        clothRepository.deleteById(id);
        return id;
    }
}
