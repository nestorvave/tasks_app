package com.nestorvave.tasks_app.domain.dto.TaskList;

import java.util.List;
import java.util.UUID;

import com.nestorvave.tasks_app.domain.dto.Task.TaskDto;

public record TaskListDto(
		UUID id,
		String title,
		String description,
		Integer count,
		Double progress,
		List<TaskDto> tasks) {

}
