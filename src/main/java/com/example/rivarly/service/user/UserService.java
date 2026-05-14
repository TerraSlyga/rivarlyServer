package com.example.rivarly.service.user;

import com.example.rivarly.dto.user.PasswordChangeDTO;
import com.example.rivarly.model.user.Users;
import com.example.rivarly.repository.user.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UsersRepository usersRepository;

    private final PasswordEncoder passwordEncoder;

    public void changePassword(UUID id, PasswordChangeDTO passwordChangeDTO){
        Users user = usersRepository.findById(id).orElseThrow(() -> new RuntimeException("User with id" + id + "not found!"));

        if (!passwordEncoder.matches(passwordChangeDTO.getOldPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Old password is incorrect!");
        }
        String newHashedPassword = passwordEncoder.encode(passwordChangeDTO.getNewPassword());
        user.setPassword(newHashedPassword);
        usersRepository.save(user);

    }

}
