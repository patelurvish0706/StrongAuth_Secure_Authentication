package com.patelurvish0706.StrongAuth.service;

import com.patelurvish0706.StrongAuth.io.ProfileRequest;
import com.patelurvish0706.StrongAuth.io.ProfileResponse;

public interface ProfileService {
    ProfileResponse createProfile(ProfileRequest request);

    ProfileResponse getProfile(String email);

    void sendResetOtp(String email);

    void resetPassword(String email, String otp, String newPassword);

    void sendOtp(String email);

    void verifyOtp(String email, String otp);
}
