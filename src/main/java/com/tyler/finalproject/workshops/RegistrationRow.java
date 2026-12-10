package com.tyler.finalproject.workshops;

import java.time.LocalDateTime;

public record RegistrationRow(
		Long bookingId,
		String studentName,
		String studentEmail,
		LocalDateTime bookedAt
) {}