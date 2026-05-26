package com.example.store_clothers.api.controller;

import com.example.store_clothers.dto.cloth.ClothDto;
import com.example.store_clothers.dto.cloth.ClothResponseDto;
import com.example.store_clothers.service.ClothService;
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
@RequestMapping(ClothController.PATH)
public class ClothController {

    public static final String PATH = "/api/v1/cloth";

    private final ClothService clothService;

    @GetMapping("/find")
    public List<ClothResponseDto> getClothList() {
        return clothService.getClothList();
    }

    @GetMapping("/{id}")
    public ClothResponseDto getCloth(@PathVariable(name = "id") UUID id) {
        return clothService.getCloth(id);
    }

    @PostMapping()
    public UUID createCloth(@Valid @RequestBody ClothDto dto) {
        return clothService.createCloth(dto);
    }

    @PutMapping("/{id}")
    public ClothResponseDto updateCloth(@PathVariable(name = "id") UUID id,
                                        @RequestBody ClothDto dto) {
        return clothService.updateCloth(id, dto);
    }

    @DeleteMapping("/{id}")
    public UUID deleteCloth(@PathVariable(name = "id") UUID id) {
        return clothService.deleteCloth(id);
    }
}
