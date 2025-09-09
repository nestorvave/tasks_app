package com.nestorvave.tasks_app.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nestorvave.tasks_app.domain.dto.User.UserResponseDto;
import com.nestorvave.tasks_app.domain.entities.User.User;
import com.nestorvave.tasks_app.services.User.UserService;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/users")
public class UserController {

	private final UserService userService;

	public UserController(UserService userService) {
		this.userService = userService;
	}

	@PostMapping
	public UserResponseDto createUser(@RequestBody User user) {
		return userService.createUser(user);
	}

}
