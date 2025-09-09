package com.nestorvave.tasks_app.mappers.Task;

import com.nestorvave.tasks_app.domain.dto.Task.TaskDto;
import com.nestorvave.tasks_app.domain.entities.Task.Task;

public interface TaskMapper {

	Task fromDto(TaskDto taskDto);

	TaskDto toDto(Task task);

}
