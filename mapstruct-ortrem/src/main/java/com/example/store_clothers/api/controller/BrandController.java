package com.example.store_clothers.api.controller;

import com.example.store_clothers.dto.brand.BrandDto;
import com.example.store_clothers.dto.brand.BrandResponseDto;
import com.example.store_clothers.service.BrandService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequiredArgsConstructor
@RequestMapping(BrandController.PATH)
public class BrandController {

    public static final String PATH = "/api/v1/brand";

    private final BrandService brandService;

    @GetMapping("/find")
    public List<BrandResponseDto> getClothList() {
        return brandService.getBrandList();
    }

    @GetMapping("/{id}")
    public BrandResponseDto getCloth(@PathVariable(name = "id") UUID id) {
        return brandService.getBrand(id);
    }

    @PostMapping()
    public UUID createCloth(@Valid @RequestBody BrandDto dto) {
        return brandService.createBrand(dto);
    }

    @PutMapping("/{id}")
    public BrandResponseDto updateCloth(@PathVariable(name = "id") UUID id,
                                        @RequestBody BrandDto dto) {
        return brandService.updateBrand(id, dto);
    }

    @DeleteMapping("/{id}")
    public UUID deleteCloth(@PathVariable(name = "id") UUID id) {
        return brandService.deleteBrand(id);
    }
}
