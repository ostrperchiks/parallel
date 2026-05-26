package com.example.store_clothers.service.impl;

import com.example.store_clothers.domain.repository.BrandRepository;
import com.example.store_clothers.dto.brand.BrandDto;
import com.example.store_clothers.dto.brand.BrandResponseDto;
import com.example.store_clothers.mapper.BrandMapper;
import com.example.store_clothers.service.BrandService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService {

    private final BrandRepository brandRepository;

    //todo реализовать маппер
    private final BrandMapper brandMapper;

    @Override
    public List<BrandResponseDto> getBrandList() {
        return List.of();
    }

    @Override
    public BrandResponseDto getBrand(UUID id) {
        return null;
    }

    @Override
    public UUID createBrand(BrandDto dto) {
        return null;
    }

    @Override
    public BrandResponseDto updateBrand(UUID id, BrandDto dto) {
        return null;
    }

    @Override
    public UUID deleteBrand(UUID id) {
        return null;
    }
}
