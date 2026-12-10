CREATE TABLE booking
(
    id          BIGINT AUTO_INCREMENT NOT NULL,
    student_id  BIGINT   NOT NULL,
    workshop_id BIGINT   NOT NULL,
    booked_at   DATETIME NOT NULL,
    CONSTRAINT pk_booking PRIMARY KEY (id),
    CONSTRAINT fk_booking_student  FOREIGN KEY (student_id)  REFERENCES app_user (id),
    CONSTRAINT fk_booking_workshop FOREIGN KEY (workshop_id) REFERENCES workshop (id),
    CONSTRAINT uq_booking_student_workshop UNIQUE (student_id, workshop_id)
);