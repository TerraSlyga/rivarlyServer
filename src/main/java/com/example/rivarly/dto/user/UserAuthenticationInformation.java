package com.example.rivarly.dto.user;

import com.example.rivarly.model.user.Role;
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserAuthenticationInformation extends UserBaseInformation{
    @JsonIgnore
    private String token;
    private Set<Role> roles;
}
