package com.example.rivarly.model.team;

import com.example.rivarly.model.user.Users;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;
import java.util.UUID;

@Entity
@Table
@Getter
@Setter
public class Team {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(length = 50, nullable = false)
    private String title;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "personId")
    private Users captain;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable
    private Set<Users> members;

    @Embedded
    private TeamProfile profile;
}