package com.workatools.services;

import com.workatools.dtos.SigninDTO;
import com.workatools.dtos.SigninResponseDTO;

public interface AuthService {
    
    public SigninResponseDTO signin(SigninDTO signinDTO);
    
}
