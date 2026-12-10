CREATE TABLE workshop
(
    id               BIGINT AUTO_INCREMENT NOT NULL,
    title            VARCHAR(255) NOT NULL,
    category         VARCHAR(255) NOT NULL,
    presenter        VARCHAR(255) NOT NULL,
    duration_minutes INT          NOT NULL,
    capacity         INT          NOT NULL,
    CONSTRAINT pk_workshop PRIMARY KEY (id)
);