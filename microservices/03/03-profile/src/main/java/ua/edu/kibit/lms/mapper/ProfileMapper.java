package ua.edu.kibit.lms.mapper;

import ua.edu.kibit.lms.dto.ProfileData;
import ua.edu.kibit.lms.entity.Profile;

public class ProfileMapper {

    public static Profile toProfile(ProfileData profileData) {
        return mapProfileDataToProfile(profileData, new Profile());
    }

    public static Profile mapProfileDataToProfile(ProfileData profileData, Profile profile) {
        profile.setName(profileData.getName());
        profile.setEmail(profileData.getEmail());
        profile.setMobileNumber(profileData.getMobileNumber());
        return profile;
    }

    public static ProfileData toProfileData(Profile profile) {
        return mapProfileToProfileData(profile, new ProfileData());
    }

    public static ProfileData mapProfileToProfileData(Profile profile, ProfileData profileData) {
        profileData.setName(profile.getName());
        profileData.setEmail(profile.getEmail());
        profileData.setMobileNumber(profile.getMobileNumber());
        return profileData;
    }
}
