package com.smu.reservation.reservation.service;

import com.smu.reservation.reservation.ReservationStatus;
import com.smu.reservation.reservation.dto.ReservationResponse;
import com.smu.reservation.reservation.entity.Reservation;
import com.smu.reservation.reservation.repository.ReservationRepository;
import com.smu.reservation.room.repository.RoomRepository;

import org.springframework.cglib.core.Local;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;
    private final RoomRepository roomRepository;

    public ReservationService(ReservationRepository reservationRepository, RoomRepository roomRepository) {
        this.reservationRepository = reservationRepository;
        this.roomRepository = roomRepository;
    }

    public List<ReservationResponse> getReservations() {
        List<Reservation> reservations = reservationRepository.findByStatus(ReservationStatus.RESERVED);
        List<ReservationResponse> reservationResponses = new ArrayList<>();
        for (Reservation reservation : reservations) {
            reservationResponses.add(new ReservationResponse(
                    reservation.getId(), reservation.getRoomId(), reservation.getStartTime(), reservation.getEndTime())
            );
        }
        return reservationResponses;
    }

    @Transactional
    public ReservationResponse createReservation(Long roomId, LocalDateTime startTime, LocalDateTime endTime) {
        if (roomRepository.findWithLockById(roomId).isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }

        if (reservationRepository.existsByRoomIdAndStatusAndEndTimeGreaterThanAndStartTimeLessThan(roomId, ReservationStatus.RESERVED, startTime, endTime)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "중복 예약");
        }

        //todo: Login System 구현 후 studentId 필드 하드코딩 한 것 수정하기
        Reservation reservation = new Reservation(roomId, startTime, endTime, LocalDateTime.now(), "202600000");

        reservationRepository.save(reservation);

        return new ReservationResponse(reservation.getId(), reservation.getRoomId(), startTime, endTime);
    }

    @Transactional
    public void cancelReservation(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND)
        );

        if (LocalDateTime.now().isAfter(reservation.getStartTime())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT);
        }

        reservation.cancel();
    }
}
