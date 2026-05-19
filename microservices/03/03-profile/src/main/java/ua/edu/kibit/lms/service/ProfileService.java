package ua.edu.kibit.lms.service;

import ua.edu.kibit.lms.dto.ProfileData;

public interface ProfileService {
    void createProfile(ProfileData profileData);

    ProfileData retrieveProfile(String email);

    boolean updateProfile(ProfileData profileData);

    boolean deleteProfile(String email);
}
