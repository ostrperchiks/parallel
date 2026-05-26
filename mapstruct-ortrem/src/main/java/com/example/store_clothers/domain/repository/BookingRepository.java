package com.example.store_clothers.domain.repository;

import com.example.store_clothers.domain.entity.Booking;
import com.example.store_clothers.domain.entity.MeetingRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface BookingRepository extends JpaRepository<Booking, UUID> {

    List<Booking> findByUserId(UUID userId);

    List<Booking> findByMeetingRoomId(UUID meetingRoomId);

    @Query("SELECT b FROM Booking b WHERE b.meetingRoom = :meetingRoom " +
           "AND NOT (b.endTime <= :startTime OR b.startTime >= :endTime) " +
           "AND b.status NOT IN ('CANCELLED')")
    List<Booking> findConflictingBookings(
        @Param("meetingRoom") MeetingRoom meetingRoom,
        @Param("startTime") LocalDateTime startTime,
        @Param("endTime") LocalDateTime endTime
    );
}
