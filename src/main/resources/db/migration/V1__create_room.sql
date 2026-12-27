CREATE TABLE room(
     id         BIGINT          NOT NULL AUTO_INCREMENT,
     number     VARCHAR(20)     NOT NULL UNIQUE,
     name       VARCHAR(20),
     building   VARCHAR(30)     NOT NULL,
     floor      VARCHAR(20)     NOT NULL,
     status     VARCHAR(20)     NOT NULL,
     PRIMARY KEY(id)
);