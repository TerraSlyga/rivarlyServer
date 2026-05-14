package com.example.rivarly.mapper;

import com.example.rivarly.dto.user.UserAuthenticationInformation;
import com.example.rivarly.dto.user.UserBaseInformation;
import com.example.rivarly.dto.user.UserExpandedInformation;
import com.example.rivarly.model.user.Users;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import com.example.rivarly.model.user.Profile;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(source = "user.id", target = "id")
    @Mapping(source = "user.nickname", target = "nickname")
    @Mapping(source = "user.password", target = "password", ignore = true)
    UserExpandedInformation toProfileDto(Profile profile);

    @Mapping(source = "user.id", target = "id")
    @Mapping(source = "user.nickname", target = "nickname")
    @Mapping(target = "password", ignore = true)
    @Mapping(source = "user.role", target = "roles")
    @Mapping(source = "token", target = "token")
    UserAuthenticationInformation toAuthenticationDto(Users user, String token);

    @Mapping(target = "user.id", source = "id")
    @Mapping(target = "user.nickname", source = "nickname")
    @Mapping(target = "user.password", source = "password")
    Profile toProfileModel(UserExpandedInformation dto);

    @Mapping(target = "password", source = "password")
    Users toUserModel(UserBaseInformation dto);
}
