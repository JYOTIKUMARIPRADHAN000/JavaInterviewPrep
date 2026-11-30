package com.revision.purpleStore.mapper;

import com.revision.purpleStore.dto.UserDTO;
import com.revision.purpleStore.entity.User;

public class UserMapper {
    public static UserDTO toDTO(User savedUser) {
        UserDTO userDto=new UserDTO();

        userDto.setId(savedUser.getId());
        userDto.setFullName(savedUser.getFullName());
        userDto.setEmail(savedUser.getEmail());
        userDto.setRole(savedUser.getRole());


        return userDto;
    }

    public static User toEntity(UserDTO userDTO){
        User createdUser=new User();
        createdUser.setEmail(userDTO.getEmail());
        createdUser.setFullName(userDTO.getFullName());
        createdUser.setRole(userDTO.getRole());
        createdUser.setPassword(userDTO.getPassword());

        return createdUser;
    }
}

