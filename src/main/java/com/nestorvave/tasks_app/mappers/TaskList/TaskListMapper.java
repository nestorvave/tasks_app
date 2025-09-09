package com.nestorvave.tasks_app.mappers.TaskList;

import com.nestorvave.tasks_app.domain.dto.TaskList.TaskListDto;
import com.nestorvave.tasks_app.domain.entities.TaskList.TaskList;

public interface TaskListMapper {

	TaskList fromDto(TaskListDto taskListDto);

	TaskListDto toDto(TaskList taskList);

}
