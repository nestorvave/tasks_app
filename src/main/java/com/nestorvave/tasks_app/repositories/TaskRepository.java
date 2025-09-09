package com.nestorvave.tasks_app.repositories;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nestorvave.tasks_app.domain.entities.Task.Task;

@Repository
public interface TaskRepository extends JpaRepository<Task, UUID> {

	List<Task> findByTaskListId(UUID taskListId);

	Optional<Task> findByTaskListIdAndId(UUID taskListId, UUID id);

	void deleteByTaskListIdAndId(UUID taskListId, UUID id);

}
