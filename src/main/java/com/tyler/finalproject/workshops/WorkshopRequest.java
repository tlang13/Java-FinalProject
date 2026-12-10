package com.tyler.finalproject.workshops;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record WorkshopRequest(
	@NotBlank(message = "Title is required")
	@Size(max = 100, message = "Title must not exceed 100 characters")
	String title,

	@NotBlank(message = "Category is required")
	@Size(max = 40, message = "Category must not exceed 40 characters")
	String category,

	@NotBlank(message = "Presenter is required")
	@Size(max = 100, message = "Presenter must not exceed 100 characters")
	String presenter,

	@NotBlank(message = "Duration is required")
	int durationMinutes,

	@NotBlank(message = "Capacity is required")
	int capacity
) {


}