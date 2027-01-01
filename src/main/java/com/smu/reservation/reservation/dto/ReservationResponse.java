package com.smu.reservation.reservation.dto;

import java.time.LocalDateTime;

public class ReservationResponse {
    private Long id;
    private Long roomId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    public ReservationResponse(Long id, Long roomId, LocalDateTime startTime, LocalDateTime endTime) {
        this.id = id;
        this.roomId = roomId;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    public Long getId() {
        return id;
    }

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
