package com.tyler.finalproject.workshops;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "workshop")
public class Workshop {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false)
	private String title;

	@Column(nullable = false)
	private String category;

	@Column(nullable = false)
	private String presenter;

	@Column(name = "duration_minutes", nullable = false)
	private int durationMinutes;

	@Column(nullable = false)
	private int capacity;

	@Column(name = "start_time", nullable = false)
	private LocalDateTime startTime;

	public Workshop() {}

	public Workshop(Long id, String title, String category, String presenter, int durationMinutes, int capacity) {
		this.id = id;
		this.title = title;
		this.category = category;
		this.presenter = presenter;
		this.durationMinutes = durationMinutes;
		this.capacity = capacity;
	}

	public Workshop(String title, String category, String presenter, int durationMinutes, int capacity) {
		this.title = title;
		this.category = category;
		this.presenter = presenter;
		this.durationMinutes = durationMinutes;
		this.capacity = capacity;
	}

	public Workshop(String title, String category, String presenter, int durationMinutes, int capacity, LocalDateTime startTime) {
		this.title = title;
		this.category = category;
		this.presenter = presenter;
		this.durationMinutes = durationMinutes;
		this.capacity = capacity;
		this.startTime = startTime;
	}

	public void updateWorkshop(String title, String category, String presenter, int durationMinutes, int capacity) {
		this.title = title;
		this.category = category;
		this.presenter = presenter;
		this.durationMinutes = durationMinutes;
		this.capacity = capacity;
	}

	public void updateWorkshop(String title, String category, String presenter, int durationMinutes, int capacity, LocalDateTime startTime) {
		this.title = title;
		this.category = category;
		this.presenter = presenter;
		this.durationMinutes = durationMinutes;
		this.capacity = capacity;
		this.startTime = startTime;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	public String getPresenter() {
		return presenter;
	}

	public void setPresenter(String presenter) {
		this.presenter = presenter;
	}

	public int getDurationMinutes() {
		return durationMinutes;
	}

	public void setDurationMinutes(int durationMinutes) {
		this.durationMinutes = durationMinutes;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public LocalDateTime getStartTime() {
		return startTime;
	}

	public void setStartTime(LocalDateTime startTime) {
		this.startTime = startTime;
	}
}