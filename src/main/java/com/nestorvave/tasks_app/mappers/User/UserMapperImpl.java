package com.nestorvave.tasks_app.mappers.User;

import java.util.Collections;

import org.springframework.stereotype.Component;

import com.nestorvave.tasks_app.domain.dto.User.UserResponseDto;
import com.nestorvave.tasks_app.domain.entities.User.User;

@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User fromDto(UserResponseDto userResponseDto) {
        return new User(
                userResponseDto.id(),
                userResponseDto.username(),
                userResponseDto.email(),
                null,
                null,
                Collections.emptyList());
    }

    @Override
    public UserResponseDto toDto(User user) {
        return new UserResponseDto(
                user.getId(),
                user.getUsername(),
                user.getEmail());
    }

}
