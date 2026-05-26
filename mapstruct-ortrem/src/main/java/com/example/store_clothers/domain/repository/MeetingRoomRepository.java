package com.example.store_clothers.domain.repository;

import com.example.store_clothers.domain.entity.MeetingRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MeetingRoomRepository extends JpaRepository<MeetingRoom, UUID> {

    List<MeetingRoom> findByIsActiveTrue();
}
