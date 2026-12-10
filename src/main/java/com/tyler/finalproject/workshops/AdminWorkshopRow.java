package com.tyler.finalproject.workshops;

import java.time.LocalDateTime;

public record AdminWorkshopRow(
		Long id,
		String title,
		LocalDateTime startTime,
		int capacity,
		long bookingCount,
		long seatsLeft
) {}