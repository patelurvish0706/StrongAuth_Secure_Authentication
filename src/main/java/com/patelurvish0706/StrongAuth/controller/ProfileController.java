package com.patelurvish0706.StrongAuth.controller;

import com.patelurvish0706.StrongAuth.io.ProfileRequest;
import com.patelurvish0706.StrongAuth.io.ProfileResponse;
import com.patelurvish0706.StrongAuth.service.EmailService;
import com.patelurvish0706.StrongAuth.service.ProfileService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.CurrentSecurityContext;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@AllArgsConstructor
public class ProfileController {

    private final ProfileService profileService;
    private final EmailService emailService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody ProfileRequest request) {

        try {

            ProfileResponse profile = profileService.createProfile(request);

            emailService.sendWelcomeMail(
                    profile.getEmail(),
                    profile.getName());

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(profile);
        } catch (ResponseStatusException e) {

            Map<String, Object> error = new java.util.HashMap<>();
            error.put("error", true);
            error.put("message", e.getReason());
            return ResponseEntity.status(e.getStatusCode()).body(error);
        }
    }

    @GetMapping("/profile")
    public ProfileResponse getProfile(@CurrentSecurityContext(expression = "authentication?.name") String email) {
        return profileService.getProfile(email);
    }

}
