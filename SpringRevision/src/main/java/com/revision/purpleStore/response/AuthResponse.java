package com.revision.purpleStore.response;
import com.revision.purpleStore.dto.UserDTO;

import lombok.Data;

public class AuthResponse {
    private String jwt;
    private String message;
    private UserDTO user;
	public String getJwt() {
		return jwt;
	}
	public String getMessage() {
		return message;
	}
	public UserDTO getUser() {
		return user;
	}
	public void setJwt(String jwt) {
		this.jwt = jwt;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public void setUser(UserDTO user) {
		this.user = user;
	}

}

