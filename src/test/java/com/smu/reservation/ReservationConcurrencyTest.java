package com.smu.reservation;

import com.smu.reservation.reservation.service.ReservationService;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.assertj.core.api.Assertions;
import org.springframework.jdbc.core.JdbcTemplate;

import java.time.LocalDateTime;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

@SpringBootTest
public class ReservationConcurrencyTest {
    @Autowired
    private ReservationService reservationService;

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Test
    @DisplayName("동시에 예약하면 하나만 성공한다")
    public void onlyOneSucceedsWhenReservedSimultaneously() throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(10);
        CountDownLatch start = new CountDownLatch(1);
        CountDownLatch done = new CountDownLatch(10);
        AtomicInteger successCount = new AtomicInteger();

        for (int i = 0; i < 10; i++) {
            // submit(() -> { ... })은 "이 안의 일을 스레드 하나에 맡긴다"
            executor.submit(() -> {
                try {
                    // 1. 출발 신호 기다리기
                    start.await();
                    // 2. 예약하기
                    reservationService.createReservation(1L,
                            LocalDateTime.of(2099, 1, 1, 15, 0),
                            LocalDateTime.of(2099, 1, 1, 17, 0)
                    );

                    // 3. 성공 수 올리기
                    successCount.addAndGet(1);
                } catch (Exception e) {
                    // 거절된 경우: 할 일 없음
                } finally {
                    // 4. 도착했다고 알리기
                    done.countDown();
                }
            });
        }

        // 5. 출발 신호 주기
        start.countDown();

        // 6. 모두 도착할 때까지 기다리기
        done.await();

        // 7. 성공이 1개인지 확인하기
        Assertions.assertThat(successCount.get()).isEqualTo(1);
    }

    @AfterEach
    public void afterEach() {
        jdbcTemplate.update("DELETE FROM reservation WHERE start_time >= '2099-01-01';");
    }
}
