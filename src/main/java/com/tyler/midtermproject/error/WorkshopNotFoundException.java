package com.tyler.midtermproject.error;

public class WorkshopNotFoundException extends RuntimeException {
	public WorkshopNotFoundException(long id) {
		super("Workshop " + id + " not found.");
	}
}