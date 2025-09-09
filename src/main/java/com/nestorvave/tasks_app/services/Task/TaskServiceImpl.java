package com.nestorvave.tasks_app.services.Task;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.nestorvave.tasks_app.domain.entities.Task.Task;
import com.nestorvave.tasks_app.domain.entities.Task.TaskPriority;
import com.nestorvave.tasks_app.domain.entities.Task.TaskStatus;
import com.nestorvave.tasks_app.domain.entities.TaskList.TaskList;
import com.nestorvave.tasks_app.repositories.TaskListRepository;
import com.nestorvave.tasks_app.repositories.TaskRepository;

import jakarta.transaction.Transactional;

@Service
public class TaskServiceImpl implements TaskService {

	private final TaskRepository taskRepository;
	private final TaskListRepository taskListRepository;

	public TaskServiceImpl(TaskRepository taskRepository, TaskListRepository taskListRepository) {
		this.taskRepository = taskRepository;
		this.taskListRepository = taskListRepository;
	}

	@Override
	public List<Task> listTasks(UUID id) {
		return taskRepository.findByTaskListId(id);
	}

	@Override
	public Task createTask(UUID taskListId, Task task) {
		TaskList taskList = taskListRepository.findById(taskListId)
				.orElseThrow(() -> new IllegalArgumentException("TaskList not found"));
		if (null != task.getId()) {
			throw new IllegalArgumentException("Task already have an id");
		}
		if (null == task.getTitle() || task.getTitle().isBlank()) {
			throw new IllegalArgumentException("Task title is required");
		}

		TaskPriority taskPriority = Optional.ofNullable(task.getPriority()).orElse(TaskPriority.MEDIUM);

		TaskStatus taskStatus = TaskStatus.OPEN;
		LocalDateTime now = LocalDateTime.now();
		Task taskToSave = new Task(
				null,
				task.getTitle(),
				task.getDescription(),
				task.getDueDate(),
				taskPriority,
				taskStatus,
				taskList,
				null,
				now,
				now);
		return taskRepository.save(taskToSave);

	}

	@Override
	public Optional<Task> getTask(UUID taskListId, UUID taskId) {
		return taskRepository.findByTaskListIdAndId(taskListId, taskId);
	}

	@Override
	public Task updateTask(UUID taskListId, UUID taskId, Task task) {
		Optional<Task> taskExists = taskRepository.findByTaskListIdAndId(taskListId, taskId);
		if (taskExists.isEmpty()) {
			throw new IllegalArgumentException("Task not found");
		}

		if (!Objects.equals(task.getId(), taskId)) {
			throw new IllegalArgumentException("Task id does not match");
		}

		if (null == task.getId()) {
			throw new IllegalArgumentException("Task id is required");
		}
		if (null == task.getTitle() || task.getTitle().isBlank()) {
			throw new IllegalArgumentException("Task title is required");
		}

		if (null == task.getPriority()) {
			throw new IllegalArgumentException("Task priority is required");
		}

		if (null == task.getStatus()) {
			throw new IllegalArgumentException("Task status is required");
		}

		taskExists.get().setTitle(task.getTitle());
		taskExists.get().setDescription(task.getDescription());
		taskExists.get().setDueDate(task.getDueDate());
		taskExists.get().setPriority(task.getPriority());
		taskExists.get().setStatus(task.getStatus());
		taskExists.get().setUpdatedAt(LocalDateTime.now());

		Task taskUpdated = taskRepository.save(taskExists.get());

		return taskUpdated;
	}

	@Transactional
	@Override
	public void deleteTask(UUID taskListId, UUID taskId) {
		taskRepository.deleteByTaskListIdAndId(taskListId, taskId);
	}

}
