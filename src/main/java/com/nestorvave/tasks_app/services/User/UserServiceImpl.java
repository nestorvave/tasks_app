package com.nestorvave.tasks_app.services.User;

import java.time.LocalDateTime;
import java.util.Collections;

import org.springframework.stereotype.Service;

import com.nestorvave.tasks_app.domain.dto.User.UserResponseDto;
import com.nestorvave.tasks_app.domain.entities.User.User;
import com.nestorvave.tasks_app.mappers.User.UserMapper;
import com.nestorvave.tasks_app.repositories.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;
	private final UserMapper userMapper;

	public UserServiceImpl(UserRepository userRepository, UserMapper userMapper) {
		this.userRepository = userRepository;
		this.userMapper = userMapper;
	}

	@Override
	public UserResponseDto createUser(User user) {
		LocalDateTime now = LocalDateTime.now();
		User userDto = userRepository
				.save(new User(null, user.getUsername(), user.getEmail(), now, now, Collections.emptyList()));
		return userMapper.toDto(userDto);
	}

}
