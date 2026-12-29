CREATE TABLE reservation (
    id              BIGINT          NOT NULL AUTO_INCREMENT,
    student_id      VARCHAR(20)     NOT NULL,
    start_time      DATETIME        NOT NULL,
    end_time        DATETIME        NOT NULL,
    room_id         BIGINT          NOT NULL,
    created_at      DATETIME        NOT NULL,

    PRIMARY KEY(id),
    FOREIGN KEY(room_id) REFERENCES room(id)
);