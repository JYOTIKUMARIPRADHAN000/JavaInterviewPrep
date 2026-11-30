package com.revision.purpleStore.service;

import com.revision.purpleStore.dto.UserDTO;
import com.revision.purpleStore.response.AuthResponse;

public interface AuthService {
    AuthResponse signup(UserDTO userDto)throws Exception;
    AuthResponse login(UserDTO userDto)throws Exception;
}
