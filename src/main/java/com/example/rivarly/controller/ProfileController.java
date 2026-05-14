package com.example.rivarly.controller;

import com.example.rivarly.dto.user.PasswordChangeDTO;
import com.example.rivarly.dto.user.UserExpandedInformation;
import com.example.rivarly.model.user.Profile;
import com.example.rivarly.service.user.ProfileService;
import com.example.rivarly.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("api/profile")
@RequiredArgsConstructor
public class ProfileController {

    private final ProfileService profileService;
    private final UserService userService;

    @GetMapping("/{userId}")
    public ResponseEntity<UserExpandedInformation> getProfile(@PathVariable UUID userId) {
        return ResponseEntity.ok(profileService.getProfileByID(userId));
    }

    @PostMapping("/{userId}")
    public ResponseEntity<UserExpandedInformation> updateProfile(@PathVariable UUID userId, @RequestBody UserExpandedInformation userExpandedInformation) {
        return ResponseEntity.ok(profileService.updateProfile(userId, userExpandedInformation));
    }

    @PostMapping("/changePassword/{userId}")
    public ResponseEntity<String> changePassword(@PathVariable UUID userId, @RequestBody PasswordChangeDTO passwordChangeDTO){
        try{
            userService.changePassword(userId, passwordChangeDTO);
            return ResponseEntity.ok().build();}
        catch (Exception e){
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
