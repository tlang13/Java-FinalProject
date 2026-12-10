package com.tyler.finalproject.workshops;

import jakarta.validation.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

public class WorkshopForm {

	@NotBlank(message = "Title is required.")
	@Size(max = 100, message = "Title must be at most 100 characters.")
	private String title;

	@NotBlank(message = "Category is required.")
	@Size(max = 40, message = "Category must be at most 40 characters.")
	private String category;

	@NotBlank(message = "Presenter is required.")
	@Size(max = 100, message = "Presenter must be at most 100 characters.")
	private String presenter;

	@NotNull(message = "Duration is required.")
	@Min(value = 15, message = "Duration must be between 15 and 480 minutes.")
	@Max(value = 480, message = "Duration must be between 15 and 480 minutes.")
	private Integer durationMinutes;

	@NotNull(message = "Capacity is required.")
	@Min(value = 1, message = "Capacity must be between 1 and 500.")
	@Max(value = 500, message = "Capacity must be between 1 and 500.")
	private Integer capacity;

	@NotNull(message = "Start time is required.")
	@DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
	private LocalDateTime startTime;

	public String getTitle() { return title; }
	public void setTitle(String title) { this.title = title; }
	public String getCategory() { return category; }
	public void setCategory(String category) { this.category = category; }
	public String getPresenter() { return presenter; }
	public void setPresenter(String presenter) { this.presenter = presenter; }
	public Integer getDurationMinutes() { return durationMinutes; }
	public void setDurationMinutes(Integer durationMinutes) { this.durationMinutes = durationMinutes; }
	public Integer getCapacity() { return capacity; }
	public void setCapacity(Integer capacity) { this.capacity = capacity; }
	public LocalDateTime getStartTime() { return startTime; }
	public void setStartTime(LocalDateTime startTime) { this.startTime = startTime; }
}