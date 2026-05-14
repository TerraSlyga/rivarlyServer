package com.example.rivarly.dto.user;

import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.*;


import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserBaseInformation {
    private UUID id;
    private String nickname;
    private String password;
}
