package com.javaexpress.user.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class CredentialDto {

	private String username;
	private String password;
	private RoleBasedAuthority roleBasedAuthority;
}
