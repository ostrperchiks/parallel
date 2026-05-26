package com.example.store_clothers.domain.repository;

import com.example.store_clothers.domain.entity.Cloth;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ClothRepository extends JpaRepository<Cloth, UUID> {

    void deleteById(UUID id);
}
