package com.tyler.finalproject.error;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice(annotations = RestController.class)
public class GlobalExceptionHandler {
	@ExceptionHandler(WorkshopNotFoundException.class)
	public ResponseEntity<Void> handleWorkshopNotFound(WorkshopNotFoundException ex) {
		return ResponseEntity.notFound().build();
	}

	@ExceptionHandler(DuplicateWorkshopException.class)
	public ResponseEntity<String> handleDuplicateWorkshop(DuplicateWorkshopException ex) {
		return ResponseEntity.status(HttpStatus.CONFLICT).body(ex.getMessage());
	}
}