package com.manitech.calendar.mapper;

import org.springframework.stereotype.Component;

import com.manitech.calendar.dto.UserDto;
import com.manitech.calendar.entity.User;

@Component
public class UserMapper {
	public User mapToUser(UserDto userDto) {
		User user = new User();
		user.setName(userDto.getName());
		user.setEmail(userDto.getEmail());
		return user;
	}
}
