package com.nestorvave.tasks_app.services.User;

import com.nestorvave.tasks_app.domain.dto.User.UserResponseDto;
import com.nestorvave.tasks_app.domain.entities.User.User;

public interface UserService {
	UserResponseDto createUser(User user);

}
