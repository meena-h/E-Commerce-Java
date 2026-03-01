package com.javaexpress.user.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.javaexpress.user.dto.UserDto;

@FeignClient(name="user-service",path="/api/users")
public interface UserFeignClient {

	@GetMapping("/username/{username}")
	UserDto getUserByUsername(@PathVariable String username);
}
