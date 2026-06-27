package com.Shumayl.demo;


import com.Shumayl.demo.Entity.SignUpResponseDTO;
import com.Shumayl.demo.Entity.User;
import com.Shumayl.demo.Entity.UserForAuthentication;
import com.Shumayl.demo.Entity.UserResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {
    @Mapping(source = "id",target = "userid")
    @Mapping(source = "name",target = "username")
    UserResponse mapUsertoUserResponse(User user);

    User mapUserResponsetoUser(UserResponse user);

    SignUpResponseDTO mapUserForAuthenticationtoSignUpResponseDTO(UserForAuthentication user);
}
