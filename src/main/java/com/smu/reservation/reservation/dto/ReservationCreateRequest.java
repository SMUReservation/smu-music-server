package com.smu.reservation.reservation.dto;

import java.time.LocalDateTime;

public class ReservationCreateRequest {
    private Long roomId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public Long getRoomId() {
        return roomId;
    }

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }
}
