package com.nestorvave.tasks_app.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nestorvave.tasks_app.domain.entities.TaskList.TaskList;

@Repository
public interface TaskListRepository extends JpaRepository<TaskList, UUID> {
	
}
