# smu-music-server

상명대학교 음악학부 연습실 예약 서비스의 Backend입니다.

## 필요한 것
- Java 21
- MySQL 8.0

## 실행 방법
1. DB 만들기: `CREATE DATABASE smu_music;`
2. 환경변수 설정: `DB_USERNAME`, `DB_PASSWORD`
3. 실행: `./gradlew bootRun` (Windows cmd는 `gradlew bootRun`)

테이블과 샘플 데이터는 서버가 켜질 때 Flyway가 만듭니다.

## API
- `GET /api/rooms`: 방 목록