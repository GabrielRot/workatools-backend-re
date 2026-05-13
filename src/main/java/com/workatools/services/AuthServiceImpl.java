package com.workatools.services;

import com.workatools.dtos.SigninDTO;
import com.workatools.dtos.SigninResponseDTO;
import com.workatools.dtos.TokenData;
import com.workatools.entities.User;
import com.workatools.securities.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public SigninResponseDTO signin(SigninDTO signinDTO) {
        User user = userService.findByEmail(signinDTO.getEmail());
        SigninResponseDTO signinResponseDTO = new SigninResponseDTO();
        
        final String message = "Email ou senha incorreto. Por favor verifique"; 
        
        if (user == null) {
            signinResponseDTO.setMessage(message);
            
            signinResponseDTO.setSuccess(false);
        
            return signinResponseDTO;
        }
        
        if (!userService.verifyPassword(signinDTO.getPassword(), user.getPassword())) {
            signinResponseDTO.setMessage(message);
            
            signinResponseDTO.setSuccess(false);
            
            return signinResponseDTO;
        }
        
        TokenData tokenData = new TokenData(user.getEmail());
        
        signinResponseDTO.setToken(jwtUtil.generateToken(tokenData));
        signinResponseDTO.setMessage("Login efetuado com sucesso");
        signinResponseDTO.setSuccess(true);
        
        return signinResponseDTO;
    }
    
}
