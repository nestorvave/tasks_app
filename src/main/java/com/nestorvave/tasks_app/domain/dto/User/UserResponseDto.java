package com.nestorvave.tasks_app.domain.dto.User;

import java.util.UUID;

public record UserResponseDto(
    	UUID id,
		String username,
		String email
) {

}
