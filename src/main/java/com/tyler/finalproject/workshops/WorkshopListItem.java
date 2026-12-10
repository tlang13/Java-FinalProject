package com.tyler.finalproject.workshops;

import java.time.LocalDateTime;
public record WorkshopListItem(Long id, String title, String category, String presenter,
                               LocalDateTime startTime, int durationMinutes,
                               int capacity, int seatsLeft, boolean full) {
}
