package com.Shumayl.demo.Security;

import com.Shumayl.demo.Entity.LoginRequestDto;
import com.Shumayl.demo.Entity.LoginResponseDto;
import com.Shumayl.demo.Entity.SignUpResponseDTO;
import com.Shumayl.demo.Entity.UserForAuthentication;
import com.Shumayl.demo.Repository.UserAuthRespo;
import com.Shumayl.demo.UserMapper;
import lombok.RequiredArgsConstructor;
import org.apache.catalina.mapper.Mapper;
import org.mapstruct.factory.Mappers;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserAuthRespo userAuthRespo;
    private final PasswordEncoder passwordEncoder;



    public LoginResponseDto getauthenticate(LoginRequestDto loginRequestDto) {
        Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );

        UserForAuthentication user = (UserForAuthentication) authenticate.getPrincipal();

        String s = authUtil.generateToken(user);

        return new LoginResponseDto(s,user.getId());


    }

    public SignUpResponseDTO getSignUp(LoginRequestDto loginRequestDto) {

        UserMapper mapper = Mappers.getMapper(UserMapper.class);
        UserForAuthentication user = userAuthRespo.findByUsername(loginRequestDto.getUsername()).orElse(null);

        if(user != null) {
           throw  new IllegalArgumentException("Username is already in use");
        }

        UserForAuthentication save = userAuthRespo.save(UserForAuthentication.builder()
                .username(loginRequestDto.getUsername())
                .password(passwordEncoder.encode(loginRequestDto.getPassword())).build());

        SignUpResponseDTO signUpResponseDTO = mapper.mapUserForAuthenticationtoSignUpResponseDTO(save);
        return signUpResponseDTO;
    }


}
