package com.example.rivarly.model.team;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@Embeddable
public class TeamProfile {

    @Column(length = 100)
    private String iconName;

    @Column(length = 255)
    private String description;
}
