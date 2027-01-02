package com.smu.reservation;

import com.smu.reservation.reservation.ReservationStatus;
import com.smu.reservation.reservation.entity.Reservation;
import com.smu.reservation.reservation.repository.ReservationRepository;
import com.smu.reservation.reservation.service.ReservationService;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@SpringBootTest
@Transactional      // Test에서 @Transactional => 무조건 rollback (실제 DB에 테스트 데이터 저장하기 때문에 필요함)
public class ReservationServiceTest {
    @Autowired
    private ReservationService reservationService;

    @Autowired
    private ReservationRepository reservationRepository;

    @Test
    public void cancelFailsWhenAlreadyStarted() {
        Reservation reservation = this.saveReservationStartingAt(LocalDateTime.now().minusHours(1));
        Assertions.assertThatThrownBy(() -> reservationService.cancelReservation(reservation.getId()))
                .extracting("statusCode")
                .isEqualTo(HttpStatus.CONFLICT);
    }

    @Test
    public void cancelSucceedsWhenNotStarted() {
        Reservation reservation = this.saveReservationStartingAt(LocalDateTime.now().plusHours(1));
        reservationService.cancelReservation(reservation.getId());
        Assertions.assertThat(reservation.getStatus()).isEqualTo(ReservationStatus.CANCELLED);
    }

    @Test
    public void cancelFailsWhenNotFound() {
        Assertions.assertThatThrownBy(() -> reservationService.cancelReservation(-1L))
                .extracting("statusCode")
                .isEqualTo(HttpStatus.NOT_FOUND);
    }

    private Reservation saveReservationStartingAt(LocalDateTime startTime) {
        return reservationRepository.save(
                new Reservation(1L, startTime, startTime.plusHours(2), LocalDateTime.now(), "202600000"));
    }
}
