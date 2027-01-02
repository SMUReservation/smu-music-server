package com.smu.reservation.reservation.repository;

import com.smu.reservation.reservation.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    boolean existsByRoomIdAndEndTimeGreaterThanAndStartTimeLessThan(Long roomId, LocalDateTime newStart, LocalDateTime newEnd);
}
