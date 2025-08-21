package com.example.user.profile.controller;

import com.example.user.profile.dto.ProfileDTO;
import com.example.user.profile.service.ProfileService;
import com.example.user.profile.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/profile")
public class ProfileController {
    private final ProfileService service;

    public ProfileController(ProfileService service) {
        this.service = service;
    }

    @PostMapping("/save/{userId}")
    public ProfileDTO saveProfile(@RequestBody ProfileDTO dto, @PathVariable Long userId) {
        return service.saveProfile(dto, userId);
    }

    @GetMapping("/{id}")
    public ProfileDTO getProfile(@PathVariable Long id) {
        return service.getProfile(id);
    }

    @PutMapping("/update/{id}")
    public ProfileDTO updateProfile(@PathVariable Long id, @RequestBody ProfileDTO dto) {
        return service.updateProfile(id, dto);
    }
}