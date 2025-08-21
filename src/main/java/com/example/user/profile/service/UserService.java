package com.example.user.profile.service;

import com.example.user.profile.dto.UserDTO;
import com.example.user.profile.entity.User;
import com.example.user.profile.mapper.UserMapper;
import com.example.user.profile.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    public UserDTO saveUser(UserDTO dto) {
        User user = UserMapper.toEntity(dto);
        return UserMapper.toDTO(repo.save(user));
    }

    public UserDTO getUser(Long id) {
        Optional<User> user = repo.findById(id);
        return user.map(UserMapper::toDTO).orElse(null);
    }

    public void deleteUser(Long id) {
        repo.deleteById(id);
    }
}