package com.tyler.finalproject.Booking;

import java.time.LocalDateTime;

public record BookingListItem(Long id, String title, String presenter,
                              LocalDateTime startTime, LocalDateTime bookedAt,
                              boolean started) {
}
