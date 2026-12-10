package com.tyler.finalproject.error;

public class WorkshopNotFoundException extends RuntimeException {
	public WorkshopNotFoundException(long id) {
		super("Workshop " + id + " not found.");
	}
}