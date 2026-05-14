package com.example.rivarly.controller;

import com.example.rivarly.dto.user.UserAuthenticationInformation;
import com.example.rivarly.dto.user.UserBaseInformation;
import com.example.rivarly.dto.user.UserExpandedInformation;
import com.example.rivarly.service.user.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @Value("${jwt.expirationTime}")
    private Integer cookieLiveTime;

    @PostMapping("/register")
    public ResponseEntity<UserAuthenticationInformation> register(
            @RequestBody UserExpandedInformation registerRequest) {

        try {
            UserAuthenticationInformation authResponse = authService.registration(registerRequest);
            return setCookieAndReturn(authResponse);
        }
        catch (IllegalAccessException _) {
            return ResponseEntity.status(409).build();
        }
    }

    @PostMapping("/login")
    public ResponseEntity<UserAuthenticationInformation> login(@RequestBody UserBaseInformation loginRequest) {
        try {
            UserAuthenticationInformation authResponse = authService.login(loginRequest);
            return setCookieAndReturn(authResponse);
        }
        catch (Exception _) {
            return ResponseEntity.status(401).build();
        }
    }

    @PostMapping("/logout")
    public ResponseEntity<UserBaseInformation> logout() {
        ResponseCookie cookie = ResponseCookie.from("accessToken", "")
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(0)
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .build();
    }

    @GetMapping("/me")
    public ResponseEntity<UserAuthenticationInformation> getCurrentUser(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return ResponseEntity.status(401).build();
        }
        return ResponseEntity.ok(authService.getCurrentPerson(authentication.getName()));
    }

    private ResponseEntity<UserAuthenticationInformation> setCookieAndReturn(UserAuthenticationInformation authResponse) {

        ResponseCookie cookie = ResponseCookie.from("accessToken", authResponse.getToken())
                .httpOnly(true)
                .secure(false)
                .path("/")
                .maxAge(cookieLiveTime)
                .sameSite("Strict")
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body(authResponse);
    }
}