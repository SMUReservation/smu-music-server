package com.smu.reservation.reservation.dto;

public class ReservationResponse {
    private Long id;
    private Long roomId;
    private String startTime;
    private String endTime;

    public ReservationResponse(Long id, Long roomId, String startTime, String endTime) {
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

    public String getStartTime() {
        return startTime;
    }

    public String getEndTime() {
        return endTime;
    }
}
