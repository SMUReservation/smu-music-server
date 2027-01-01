package com.smu.reservation.reservation.service;

import com.smu.reservation.reservation.dto.ReservationResponse;
import com.smu.reservation.reservation.entity.Reservation;
import com.smu.reservation.reservation.repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepository;

    public ReservationService(ReservationRepository reservationRepository) {
        this.reservationRepository = reservationRepository;
    }

    public List<ReservationResponse> getReservations() {
        List<Reservation> reservations = reservationRepository.findAll();
        List<ReservationResponse> reservationResponses = new ArrayList<>();
        for (Reservation reservation : reservations) {
            reservationResponses.add(new ReservationResponse(
                    reservation.getId(), reservation.getRoomId(), reservation.getStartTime(), reservation.getEndTime())
            );
        }

        return reservationResponses;
    }
}
