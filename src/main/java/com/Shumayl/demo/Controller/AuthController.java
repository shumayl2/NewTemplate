package com.Shumayl.demo.Controller;


import com.Shumayl.demo.Entity.LoginRequestDto;
import com.Shumayl.demo.Entity.LoginResponseDto;
import com.Shumayl.demo.Entity.SignUpResponseDTO;
import com.Shumayl.demo.Security.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/logn")
    public ResponseEntity<LoginResponseDto> getToken(@RequestBody LoginRequestDto loginRequestDto) {
        LoginResponseDto getauthenticate = authService.getauthenticate(loginRequestDto);
        return ResponseEntity.ok(getauthenticate);
    }

        @PostMapping("/signup")
    public ResponseEntity<SignUpResponseDTO> signUp(@RequestBody LoginRequestDto loginRequestDto){

        SignUpResponseDTO signUp = authService.getSignUp(loginRequestDto);
        return ResponseEntity.ok(signUp);


    }
}
