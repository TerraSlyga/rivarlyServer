package com.example.rivarly.service.user;

import com.example.rivarly.dto.user.UserExpandedInformation;
import com.example.rivarly.mapper.UserMapper;
import com.example.rivarly.model.user.Profile;
import com.example.rivarly.repository.user.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ProfileService {

    private final ProfileRepository profileRepository;

    private final UserMapper userMapper;

    public UserExpandedInformation getProfileByID(UUID id){
        Profile profile = profileRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profile with id" + id + "not found!"));
        return userMapper.toProfileDto(profile);
    }

    public UserExpandedInformation updateProfile(UUID id, UserExpandedInformation updatedProfile){
        Profile existingProfile = profileRepository.findById(id).orElseThrow(() -> new RuntimeException("Profile with id" + id + "not found!"));

        existingProfile.setFirstName(updatedProfile.getFirstName());
        existingProfile.setSecondName(updatedProfile.getSecondName());
        existingProfile.setEmail(updatedProfile.getEmail());
        existingProfile.setIconName(updatedProfile.getIconName());

        profileRepository.save(existingProfile);

        return userMapper.toProfileDto(existingProfile);
    }
}
