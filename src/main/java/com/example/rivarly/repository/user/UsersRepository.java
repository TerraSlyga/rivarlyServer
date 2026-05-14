package com.example.rivarly.repository.user;

import com.example.rivarly.model.user.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UsersRepository extends JpaRepository<Users, UUID> {

    Optional<Users> findByNickname(String nickname);

    boolean existsByNickname(String nickname);
    
}