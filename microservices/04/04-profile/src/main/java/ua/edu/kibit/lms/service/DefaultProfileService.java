package ua.edu.kibit.lms.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import ua.edu.kibit.lms.dto.ProfileData;
import ua.edu.kibit.lms.entity.Profile;
import ua.edu.kibit.lms.mapper.ProfileMapper;
import ua.edu.kibit.lms.repository.ProfileRepository;

import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class DefaultProfileService implements ProfileService {

    private ProfileRepository profileRepository;

    @Override
    public void createProfile(ProfileData profileData) {
        Profile profile = ProfileMapper.toProfile(profileData);
        profile.setCreatedAt(LocalDateTime.now());
        profile.setCreatedBy("system");
        profileRepository.save(profile);
    }

    @Override
    public ProfileData retrieveProfile(String email) {
        Profile profile = profileRepository.findByEmail(email).orElseThrow(
                () -> new EntityNotFoundException("Profile with email " + email + " not found")
        );
        return ProfileMapper.toProfileData(profile);
    }

    @Override
    public boolean updateProfile(ProfileData profileData) {
        String email = profileData.getEmail();
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        Profile profile = profileRepository.findByEmail(email).orElseThrow(
                () -> new EntityNotFoundException("Profile with email " + email + " not found")
        );
        Profile updatedProfile = ProfileMapper.mapProfileDataToProfile(profileData, profile);
        profileRepository.save(updatedProfile);
        return true;
    }

    @Override
    public boolean deleteProfile(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        Profile profile = profileRepository.findByEmail(email).orElseThrow(
                () -> new EntityNotFoundException("Profile with email " + email + " not found")
        );
        profileRepository.deleteById(profile.getProfileId());
        return true;
    }
}
