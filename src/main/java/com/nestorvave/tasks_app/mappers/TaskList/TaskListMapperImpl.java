package com.nestorvave.tasks_app.mappers.TaskList;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Component;

import com.nestorvave.tasks_app.domain.dto.Task.TaskDto;
import com.nestorvave.tasks_app.domain.dto.TaskList.TaskListDto;
import com.nestorvave.tasks_app.domain.entities.Task.Task;
import com.nestorvave.tasks_app.domain.entities.Task.TaskStatus;
import com.nestorvave.tasks_app.domain.entities.TaskList.TaskList;
import com.nestorvave.tasks_app.mappers.Task.TaskMapper;

@Component
public class TaskListMapperImpl implements TaskListMapper {

	private final TaskMapper taskMapper;

	public TaskListMapperImpl(TaskMapper taskMapper) {
		this.taskMapper = taskMapper;
	}

	@Override
	public TaskList fromDto(TaskListDto taskListDto) {
		List<Task> tasks = Optional.ofNullable(taskListDto.tasks())
				.map(list -> list.stream()
						.map(taskMapper::fromDto)
						.toList())
				.orElse(List.of());

		return new TaskList(
				taskListDto.id(),
				taskListDto.title(),
				taskListDto.description(),
				null, 
				null, 
				tasks);
	}

	@Override
	public TaskListDto toDto(TaskList taskList) {
		
		List<TaskDto> taskDtos = Optional.ofNullable(taskList.getTasks())
				.map(list -> list.stream()
						.map(taskMapper::toDto)
						.toList())
				.orElse(List.of());

		int count = taskDtos.size();
		double progress = calculateProgress(taskList.getTasks());

		return new TaskListDto(
				taskList.getId(),
				taskList.getTitle(),
				taskList.getDescription(),
				count,
				progress,
				taskDtos);
	}

	private double calculateProgress(List<Task> tasks) {
		if (tasks == null || tasks.isEmpty()) {
			return 0.0;
		}

		long closed = tasks.stream()
				.filter(task -> TaskStatus.CLOSED == task.getStatus())
				.count();

		return closed / (double) tasks.size();
	}
}
