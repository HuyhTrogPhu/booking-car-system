package com.bookingcar.identityservice.mapper;

import com.bookingcar.dto.request.identity.UserCreationRequest;
import com.bookingcar.dto.request.identity.UserUpdateRequest;
import com.bookingcar.dto.response.identity.UserResponse;
import com.bookingcar.identityservice.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", ignore = true)
    User toUser(UserCreationRequest request);

    @Mapping(target = "role", source = "role.role")
    @Mapping(target = "firstName", ignore = true)
    @Mapping(target = "lastName", ignore = true)
    @Mapping(target = "isActive", ignore = true)
    UserResponse toUserResponse(User user);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "username", ignore = true)
    @Mapping(target = "password", ignore = true)
    void updateUser(UserUpdateRequest request, @MappingTarget User user);

    List<UserResponse> toUserResponseList(List<User> users);

}
