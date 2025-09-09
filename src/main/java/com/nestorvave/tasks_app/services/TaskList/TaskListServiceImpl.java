package com.nestorvave.tasks_app.services.TaskList;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.nestorvave.tasks_app.domain.entities.TaskList.TaskList;
import com.nestorvave.tasks_app.repositories.TaskListRepository;

@Service
public class TaskListServiceImpl implements TaskListServices {

	private final TaskListRepository taskListRepository;

	public TaskListServiceImpl(TaskListRepository taskListRepository) {
		this.taskListRepository = taskListRepository;
	}

	@Override
	public List<TaskList> listTaskLists() {
		return taskListRepository.findAll();
	}

	@Override
	public TaskList createTaskList(TaskList taskList) {
		if (null != taskList.getId()) {
			throw new IllegalArgumentException("TaskList already have an id");
		}
		if (null == taskList.getTitle() || taskList.getTitle().isBlank()) {
			throw new IllegalArgumentException("TaskList title is required");
		}

		LocalDateTime now = LocalDateTime.now();
		return taskListRepository.save(new TaskList(
				null,
				taskList.getTitle(),
				taskList.getDescription(),
				now,
				now,
				null

		));

	}

	@Override
	public Optional<TaskList> getTaskListById(UUID id) {
		return taskListRepository.findById(id);
	}

	@Override
	public TaskList updateTaskList(UUID id, TaskList taskList) {
		if (null == taskList.getId()) {
			throw new IllegalArgumentException("TaskList id is required");
		}
		if (!Objects.equals(id, taskList.getId())) {
			throw new IllegalArgumentException("TaskList id does not match");
		}

		TaskList taskListFound = taskListRepository.findById(id)
				.orElseThrow(() -> new IllegalArgumentException("TaskList not found"));

		taskListFound.setTitle(taskList.getTitle());
		taskListFound.setDescription(taskList.getDescription());
		taskListFound.setUpdated(LocalDateTime.now());
		return taskListRepository.save(taskListFound);

	}

	@Override
	public void deleteTaskList(UUID id) {
		taskListRepository.deleteById(id);
	}

}
