package com.smu.reservation.reservation.service;

import com.smu.reservation.reservation.dto.ReservationResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ReservationService {
    public List<ReservationResponse> getReservations() {
        List<ReservationResponse> reservations = new ArrayList<>();
        reservations.add(
                new ReservationResponse(1L, 1L, "2026/12/29/18:00:00", "2026/12/29/19:00:00")
        );
        reservations.add(
                new ReservationResponse(2L, 1L, "2026/12/29/18:00:00", "2026/12/29/19:00:00")
        );
        return reservations;
    }
}
