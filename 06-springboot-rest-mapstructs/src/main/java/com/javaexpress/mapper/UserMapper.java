package com.javaexpress.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.javaexpress.dto.UserDto;
import com.javaexpress.models.User;

@Mapper(componentModel = "spring")
public interface UserMapper {

	@Mapping(target = "fname", source = "firstName")
	@Mapping(target = "lname", source = "lastName")
	@Mapping(target = "emailAddress", source = "email")
	UserDto toDto(User user);
	
	@Mapping(source = "fname", target = "firstName")
	@Mapping(source = "lname", target = "lastName")
	@Mapping(source = "emailAddress", target = "email")
	User toEntity(UserDto userDto);
}
