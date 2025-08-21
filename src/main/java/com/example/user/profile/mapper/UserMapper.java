package com.example.user.profile.mapper;


import com.example.user.profile.dto.UserDTO;
import com.example.user.profile.entity.User;

public class UserMapper {
    public static UserDTO toDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setUserId(user.getUserId());
        dto.setUsername(user.getUsername());
        dto.setUserEmail(user.getUserEmail());
        dto.setPassword(user.getPassword());
        return dto;
    }

    public static User toEntity(UserDTO dto) {
        User user = new User();
        user.setUserId(dto.getUserId());
        user.setUsername(dto.getUsername());
        user.setUserEmail(dto.getUserEmail());
        user.setPassword(dto.getPassword());
        return user;
    }
}