package com.example.rivarly.dto.user;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserExpandedInformation extends UserBaseInformation {
    private String email;
    private String iconName;
    private String firstName;
    private String secondName;
}
