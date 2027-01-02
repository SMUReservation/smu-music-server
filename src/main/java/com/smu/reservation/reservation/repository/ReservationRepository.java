package com.smu.reservation.reservation.repository;

import com.smu.reservation.reservation.ReservationStatus;
import com.smu.reservation.reservation.entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByStatus(ReservationStatus status);
    boolean existsByRoomIdAndStatusAndEndTimeGreaterThanAndStartTimeLessThan(Long roomId, ReservationStatus status, LocalDateTime newStart, LocalDateTime newEnd);
}
