package com.example.rivarly.service.user;

import com.example.rivarly.configuration.security.component.JWTUtility;
import com.example.rivarly.dto.user.UserAuthenticationInformation;
import com.example.rivarly.dto.user.UserBaseInformation;
import com.example.rivarly.dto.user.UserExpandedInformation;
import com.example.rivarly.model.user.Role;
import com.example.rivarly.model.user.Users;
import com.example.rivarly.repository.user.RoleRepository;
import com.example.rivarly.repository.user.UsersRepository;
import lombok.RequiredArgsConstructor;
import com.example.rivarly.mapper.UserMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsersRepository usersRepository;
    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    private final JWTUtility jwtUtility;

    private final UserMapper userMapper;

    public UserAuthenticationInformation registration(UserExpandedInformation userExpandedInformation) throws IllegalAccessException {

        if(usersRepository.existsByNickname(userExpandedInformation.getNickname())){
            throw new IllegalAccessException("Nickname is already taken!");
        }

        Users user = userMapper.toUserModel(userExpandedInformation);

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        Role role = roleRepository.findByTitle("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Role not found!"));

        user.getRole().add(role);

        usersRepository.save(user);

        String token = jwtUtility.generateToken(user);
        return userMapper.toAuthenticationDto(user, token);
    }

    public UserAuthenticationInformation login(UserBaseInformation loginRequest) {
        Users user;
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getNickname(),
                        loginRequest.getPassword()
                )
        );
        user = usersRepository.findByNickname(loginRequest.getNickname())
                .orElseThrow(() -> new RuntimeException("User not found with nickname: " + loginRequest.getNickname()));


        String token = jwtUtility.generateToken(user);
        return userMapper.toAuthenticationDto(user, token);
    }

    public UserAuthenticationInformation getCurrentPerson(String nickname) {
        Users user = usersRepository.findByNickname(nickname)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with nickname: " + nickname));

        return userMapper.toAuthenticationDto(user, null);
    }

}
