package com.nestorvave.tasks_app.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nestorvave.tasks_app.domain.dto.Task.TaskDto;
import com.nestorvave.tasks_app.domain.entities.Task.Task;
import com.nestorvave.tasks_app.mappers.Task.TaskMapper;
import com.nestorvave.tasks_app.services.Task.TaskService;

import java.util.List;
import java.util.UUID;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping(path = "/api/task-lists/{task_list_id}/tasks")
public class TasksController {

	private final TaskService taskService;
	private final TaskMapper taskMapper;

	public TasksController(TaskService taskService, TaskMapper taskMapper) {
		this.taskService = taskService;
		this.taskMapper = taskMapper;
	}

	@GetMapping()
	public List<TaskDto> listTasks(@PathVariable("task_list_id") UUID taskListId) {
		return taskService.listTasks(taskListId).stream()
				.map(taskMapper::toDto)
				.toList();
	}

	@PostMapping
	public TaskDto createTask(
			@PathVariable("task_list_id") UUID taskListId,
			@RequestBody TaskDto taskDto) {

		Task taskCreated = taskService.createTask(taskListId, taskMapper.fromDto(taskDto));
		return taskMapper.toDto(taskCreated);
	}

	@GetMapping("/{task_id}")
	public TaskDto getTask(
			@PathVariable("task_list_id") UUID taskListId,
			@PathVariable("task_id") UUID taskId) {
		return taskService.getTask(taskListId, taskId).map(taskMapper::toDto)
				.orElseThrow(() -> new IllegalArgumentException("Task not found"));
	}

	@PutMapping("/{task_id}")
	public TaskDto putMethodName(
			@PathVariable("task_list_id") UUID taskListId,
			@PathVariable("task_id") UUID taskId,
			@RequestBody TaskDto taskDto) {

		Task updatedTask = taskService.updateTask(taskListId, taskId, taskMapper.fromDto(taskDto));

		return taskMapper.toDto(updatedTask);
	}

	@DeleteMapping("/{task_id}")
	public void deleteTask(
			@PathVariable("task_list_id") UUID taskListId,
			@PathVariable("task_id") UUID taskId) {
		taskService.deleteTask(taskListId, taskId);
	}

}
