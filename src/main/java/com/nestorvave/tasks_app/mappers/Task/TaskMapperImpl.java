package com.nestorvave.tasks_app.mappers.Task;

import org.springframework.stereotype.Component;

import com.nestorvave.tasks_app.domain.dto.Task.TaskDto;
import com.nestorvave.tasks_app.domain.entities.Task.Task;

@Component
public class TaskMapperImpl implements TaskMapper {

	@Override
	public Task fromDto(TaskDto taskDto) {
		return new Task(
				taskDto.id(),
				taskDto.title(),
				taskDto.description(),
				taskDto.dueDate(),
				taskDto.priority(),
				taskDto.status(),
				null,
				null,
				null, 
				null);
	}

	@Override
	public TaskDto toDto(Task task) {
		return new TaskDto(
				task.getId(),
				task.getTitle(),
				task.getDescription(),
				task.getDueDate(),
				task.getPriority(),
				task.getStatus());
	}

}
