package com.nestorvave.tasks_app.repositories;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nestorvave.tasks_app.domain.entities.User.User;

public interface UserRepository extends JpaRepository<User, UUID> {
	

}
