package com.nestorvave.tasks_app.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nestorvave.tasks_app.domain.dto.TaskList.TaskListDto;
import com.nestorvave.tasks_app.domain.entities.TaskList.TaskList;
import com.nestorvave.tasks_app.mappers.TaskList.TaskListMapper;
import com.nestorvave.tasks_app.services.TaskList.TaskListServices;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping(path = "/api/task-lists")
public class TaskListController {

	private final TaskListServices taskListServices;
	private final TaskListMapper taskListMapper;

	public TaskListController(TaskListServices taskListServices, TaskListMapper taskListMapper) {
		this.taskListServices = taskListServices;
		this.taskListMapper = taskListMapper;
	}

	@GetMapping
	public List<TaskListDto> listTaskLists() {
		return taskListServices.listTaskLists().stream()
				.map(taskListMapper::toDto)
				.toList();
	}

	@PostMapping
	public TaskListDto createTaskList(@RequestBody TaskListDto taskListDto) {
		TaskList createdTaskList = taskListServices.createTaskList(
				taskListMapper.fromDto(taskListDto));

		return taskListMapper.toDto(createdTaskList);
	}

	@GetMapping("/{id}")
	public Optional<TaskListDto> getTaskList(@PathVariable UUID id) {
		return taskListServices.getTaskListById(id).map(taskListMapper::toDto);
	}

	@PutMapping("/{id}")
	public TaskListDto updateTaskList(@PathVariable UUID id, @RequestBody TaskListDto taskListDto) {

		TaskList updatedTaskList = taskListServices.updateTaskList(id, taskListMapper.fromDto(taskListDto));

		return taskListMapper.toDto(updatedTaskList);

	}

	@DeleteMapping("/{id}")
	public void deleteTaskList(@PathVariable UUID id) {
		Optional<TaskList> taskList = taskListServices.getTaskListById(id);
		if (taskList.isEmpty()) {
			throw new IllegalArgumentException("TaskList not found");
		}
		taskListServices.deleteTaskList(taskList.get().getId());
	}

}
