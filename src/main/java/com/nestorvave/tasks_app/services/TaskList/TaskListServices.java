package com.nestorvave.tasks_app.services.TaskList;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.nestorvave.tasks_app.domain.entities.TaskList.TaskList;

public interface TaskListServices {
	List<TaskList> listTaskLists();
	TaskList createTaskList(TaskList taskList);
	Optional<TaskList> getTaskListById(UUID id);
	TaskList updateTaskList(UUID id, TaskList taskList);
	void deleteTaskList(UUID id);

}
