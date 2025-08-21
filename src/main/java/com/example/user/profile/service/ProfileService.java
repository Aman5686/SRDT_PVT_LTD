package com.example.user.profile.service;

import com.example.user.profile.dto.ProfileDTO;
import com.example.user.profile.entity.Profile;
import com.example.user.profile.entity.User;
import com.example.user.profile.mapper.ProfileMapper;
import com.example.user.profile.repository.ProfileRepository;
import com.example.user.profile.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProfileService {
    private final ProfileRepository profileRepo;
    private final UserRepository userRepo;

    public ProfileService(ProfileRepository profileRepo, UserRepository userRepo) {
        this.profileRepo = profileRepo;
        this.userRepo = userRepo;
    }

    public ProfileDTO saveProfile(ProfileDTO dto, Long userId) {
        Optional<User> userOpt = userRepo.findById(userId);
        if (userOpt.isEmpty()) return null;

        Profile profile = ProfileMapper.toEntity(dto);
        profile.setUser(userOpt.get());
        return ProfileMapper.toDTO(profileRepo.save(profile));
    }

    public ProfileDTO getProfile(Long id) {
        Optional<Profile> profile = profileRepo.findById(id);
        return profile.map(ProfileMapper::toDTO).orElse(null);
    }

    public ProfileDTO updateProfile(Long id, ProfileDTO dto) {
        Optional<Profile> profileOpt = profileRepo.findById(id);
        if (profileOpt.isEmpty()) return null;

        Profile profile = profileOpt.get();
        profile.setFullName(dto.getFullName());
        profile.setDob(dto.getDob());
        profile.setPhoneNumber(dto.getPhoneNumber());
        profile.setAddress(dto.getAddress());
        return ProfileMapper.toDTO(profileRepo.save(profile));
    }
}
