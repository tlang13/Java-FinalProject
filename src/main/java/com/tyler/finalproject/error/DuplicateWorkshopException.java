package com.tyler.finalproject.error;

public class DuplicateWorkshopException extends RuntimeException {
	public DuplicateWorkshopException(String title, String presenter) {
		super("Workshop already exists: " + title + " by " + presenter);
	}
}
