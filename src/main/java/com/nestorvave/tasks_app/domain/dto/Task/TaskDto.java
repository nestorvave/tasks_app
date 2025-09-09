package com.nestorvave.tasks_app.domain.dto.Task;

import java.time.LocalDateTime;
import java.util.UUID;

import com.nestorvave.tasks_app.domain.entities.Task.TaskPriority;
import com.nestorvave.tasks_app.domain.entities.Task.TaskStatus;

public record TaskDto(
		UUID id,
		String title,
		String description,
		LocalDateTime dueDate,
		TaskPriority priority,
		TaskStatus status) {

}
