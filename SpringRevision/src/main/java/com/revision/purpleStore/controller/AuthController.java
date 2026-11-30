package com.revision.purpleStore.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.revision.purpleStore.dto.UserDTO;
import com.revision.purpleStore.response.AuthResponse;
import com.revision.purpleStore.service.AuthService;

@RestController
@RequestMapping("/auth")
public class AuthController {
    @Autowired
    AuthService authService;

    // test-> done
    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signupHandler(@RequestBody UserDTO userDto) throws Exception {

        return  ResponseEntity.ok(
                authService.signup(userDto)
        );

    }

    // test-> done
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> loginHandler(@RequestBody UserDTO userDto) throws Exception {

        return  ResponseEntity.ok(
                authService.login(userDto)
        );

    }
}

