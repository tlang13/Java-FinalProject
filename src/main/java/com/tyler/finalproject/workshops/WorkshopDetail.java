package com.tyler.finalproject.workshops;

import java.time.LocalDateTime;

public record WorkshopDetail(Long id, String title, String category, String presenter,
                             LocalDateTime startTime, int durationMinutes,
                             int capacity, int seatsLeft, String bookingStatus) {
}
