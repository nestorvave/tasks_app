package com.nestorvave.tasks_app.mappers.User;

import com.nestorvave.tasks_app.domain.dto.User.UserResponseDto;
import com.nestorvave.tasks_app.domain.entities.User.User;

public interface UserMapper {

    User fromDto(UserResponseDto userResponseDto);

    UserResponseDto toDto(User user);

}
