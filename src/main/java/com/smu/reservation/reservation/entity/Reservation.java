package com.smu.reservation.reservation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Reservation {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    //Todo: 여기까지 함. 남은 할 일: Entity 마저 구현, start/endTime type String->Datetime으로 변경 등
}
