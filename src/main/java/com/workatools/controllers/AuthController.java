package com.workatools.controllers;

import com.workatools.dtos.ResetPasswordDTO;
import com.workatools.dtos.SigninDTO;
import com.workatools.dtos.SigninResponseDTO;
import com.workatools.dtos.SignupDTO;
import com.workatools.services.AuthService;
import com.workatools.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("${api.prefix}")
public class AuthController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private AuthService authService;
    
    @PostMapping("/signin")
    public HttpEntity<SigninResponseDTO> sigin(@RequestBody SigninDTO signinDTO) {
        SigninResponseDTO signinResponseDTO = authService.signin(signinDTO);
        
        if (signinResponseDTO.isSuccess()) {
            return ResponseEntity.ok(signinResponseDTO);
        } else {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(signinResponseDTO);   
        }
    }
    
    @PostMapping("/signup")
    public HttpEntity<?> signup(@RequestBody SignupDTO signupDTO) {
        userService.create(signupDTO);
        
        return ResponseEntity.ok().build();
    }
    
    @PostMapping("/generate-token-password")
    public HttpEntity<?> generateTokenPassword(@RequestBody String email) {
        return HttpEntity.EMPTY;
    }
    
    @PostMapping("/validate-reset-password-token")
    public HttpEntity<?> validateResetPasswordToken(@RequestBody String token) {
        return HttpEntity.EMPTY;
    }
    
    @PostMapping("/reset-password")
    public HttpEntity<?> resetPassword(@RequestBody ResetPasswordDTO resetPasswordDTO) {
        return  HttpEntity.EMPTY;
    }
    
}
