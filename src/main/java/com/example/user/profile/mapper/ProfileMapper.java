package com.example.user.profile.mapper;

import com.example.user.profile.dto.ProfileDTO;
import com.example.user.profile.entity.Profile;

public class ProfileMapper {
    public static ProfileDTO toDTO(Profile profile) {
        ProfileDTO dto = new ProfileDTO();
        dto.setProfileId(profile.getProfileId());
        dto.setFullName(profile.getFullName());
        dto.setDob(profile.getDob());
        dto.setPhoneNumber(profile.getPhoneNumber());
        dto.setAddress(profile.getAddress());
        dto.setUserId(profile.getUser().getUserId());
        return dto;
    }

    public static Profile toEntity(ProfileDTO dto) {
        Profile profile = new Profile();
        profile.setProfileId(dto.getProfileId());
        profile.setFullName(dto.getFullName());
        profile.setDob(dto.getDob());
        profile.setPhoneNumber(dto.getPhoneNumber());
        profile.setAddress(dto.getAddress());
        return profile;
    }
}
