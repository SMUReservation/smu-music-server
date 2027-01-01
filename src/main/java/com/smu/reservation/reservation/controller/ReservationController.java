package com.smu.reservation.reservation.controller;

import com.smu.reservation.reservation.dto.ReservationResponse;
import com.smu.reservation.reservation.service.ReservationService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ReservationController {
    private final ReservationService reservationService;

    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }
    @GetMapping("/api/reservations")
    public List<ReservationResponse> reservations() {
        return reservationService.getReservations();
    }
}
