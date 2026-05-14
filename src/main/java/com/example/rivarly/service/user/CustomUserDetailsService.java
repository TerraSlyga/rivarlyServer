package com.example.rivarly.service.user;

import com.example.rivarly.model.user.Users;
import com.example.rivarly.repository.user.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UsersRepository personRepository;

    @NotNull
    @Override
    @Transactional
    public UserDetails loadUserByUsername(@NotNull String username) throws UsernameNotFoundException {
        Users user = personRepository.findByNickname(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));

        List<SimpleGrantedAuthority> authorities = user.getRole().stream()
                .flatMap(role -> {
                    Stream<SimpleGrantedAuthority> rStream = Stream.of(
                            new SimpleGrantedAuthority("ROLE_" + role.getTitle())
                    );

                    Stream<SimpleGrantedAuthority> pStream = role.getPrivileges().stream()
                            .map(p -> new SimpleGrantedAuthority(p.name()));

                    return Stream.concat(rStream, pStream);
                })
                .distinct()
                .toList();

        return new org.springframework.security.core.userdetails.User(
                user.getNickname(),
                user.getPassword(),
                authorities
        );
    }
}