package com.example.store_clothers.service;


import com.example.store_clothers.dto.brand.BrandDto;
import com.example.store_clothers.dto.brand.BrandResponseDto;

import java.util.List;
import java.util.UUID;

public interface BrandService {

    List<BrandResponseDto> getBrandList();

    BrandResponseDto getBrand(UUID id);

    UUID createBrand(BrandDto dto);

    BrandResponseDto updateBrand(UUID id, BrandDto dto);

    UUID deleteBrand(UUID id);
}
