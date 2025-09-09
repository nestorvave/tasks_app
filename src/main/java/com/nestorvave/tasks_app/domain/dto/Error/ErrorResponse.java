package com.nestorvave.tasks_app.domain.dto.Error;

public record ErrorResponse(
		int status,
		String message,
		String details) {

}
