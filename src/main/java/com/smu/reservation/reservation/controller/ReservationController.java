package com.smu.reservation.reservation.controller;

import com.smu.reservation.reservation.dto.ReservationCreateRequest;
import com.smu.reservation.reservation.dto.ReservationResponse;
import com.smu.reservation.reservation.service.ReservationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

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

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/api/reservations")
    public ReservationResponse createReservation(@RequestBody ReservationCreateRequest reservationCreateRequest) {
        return this.reservationService.createReservation(
                reservationCreateRequest.getRoomId(), reservationCreateRequest.getStartTime(), reservationCreateRequest.getEndTime()
        );
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/api/reservations/{id}")
    public void deleteReservation(@PathVariable Long id) {
        this.reservationService.cancelReservation(id);
    }
}
