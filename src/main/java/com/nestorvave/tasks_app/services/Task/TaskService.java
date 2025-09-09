package com.nestorvave.tasks_app.services.Task;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.nestorvave.tasks_app.domain.entities.Task.Task;

public interface TaskService {
	List<Task> listTasks(UUID id);

	Task createTask(UUID taskListId, Task task);

	Optional<Task> getTask(UUID taskListId, UUID taskId);

	Task updateTask(UUID taskListId, UUID taskId, Task task);


	void deleteTask(UUID taskListId, UUID taskId);

}