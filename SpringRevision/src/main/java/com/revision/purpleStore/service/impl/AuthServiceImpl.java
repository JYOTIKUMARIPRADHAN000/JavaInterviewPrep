package com.revision.purpleStore.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.revision.purpleStore.config.JwtProvider;
import com.revision.purpleStore.domain.UserRole;
import com.revision.purpleStore.dto.UserDTO;
import com.revision.purpleStore.entity.User;
import com.revision.purpleStore.mapper.UserMapper;
import com.revision.purpleStore.repository.UserRepository;
import com.revision.purpleStore.response.AuthResponse;
import com.revision.purpleStore.service.AuthService;

import java.time.LocalDateTime;
import java.util.Collection;

@Service
public class AuthServiceImpl implements AuthService {
    @Autowired
    UserRepository userRepository;
    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    JwtProvider jwtProvider;
    @Autowired
    CustomUserImplementation customUserImplementation;

    @Override
    public AuthResponse signup(UserDTO userDto)throws Exception {
        User user =userRepository.findByEmail(userDto.getEmail());
        if(user!=null){
            throw new Exception("email is already registered !!!");
        }
        if (userDto.getRole().equals(UserRole.ROLE_ADMIN)){
            throw new Exception("role admin is not allowed !!!");
        }
        User newUser=new User();
        newUser.setFullName(userDto.getFullName());
        newUser.setEmail(userDto.getEmail());
        newUser.setPassword(passwordEncoder.encode(userDto.getPassword()));
       
       User savedUser= userRepository.save(newUser);

        Authentication authentication = new UsernamePasswordAuthenticationToken(userDto.getEmail(),
                userDto.getPassword());
        SecurityContextHolder.getContext().setAuthentication(authentication);
        String jwt=jwtProvider.generateToken(authentication);

        AuthResponse authResponse=new AuthResponse();
        authResponse.setJwt(jwt);
        authResponse.setMessage("Registered Successfully");
        authResponse.setUser(UserMapper.toDTO(savedUser));
        return authResponse;
    }

    @Override
    public AuthResponse login(UserDTO userDto) throws Exception {
        String email=userDto.getEmail();
        String password=userDto.getPassword();
        Authentication authentication=authenticate(email,password);
        Collection<?extends GrantedAuthority> authorities=authentication.getAuthorities();
        String role=authorities.iterator().next().getAuthority();
        System.out.println(role);
        String jwt=jwtProvider.generateToken(authentication);
        User user=userRepository.findByEmail(email);

       
        userRepository.save(user);


        AuthResponse authResponse=new AuthResponse();
        authResponse.setJwt(jwt);
        authResponse.setMessage("Logged In Successfully");
        authResponse.setUser(UserMapper.toDTO(user));
        return authResponse;
    }

    private  Authentication authenticate (String email,String password) throws Exception {
        UserDetails userDetails=customUserImplementation.loadUserByUsername(email);

        if(userDetails==null){
            throw new Exception("email id doesn't exists !!!"+email);
        }
        if(!passwordEncoder.matches(password,userDetails.getPassword())){
            throw new Exception("password doesn't match");
        }
        return  new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
    }
}
