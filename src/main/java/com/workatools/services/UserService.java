package com.workatools.services;

import com.workatools.dtos.SignupDTO;
import com.workatools.entities.User;

public interface UserService {
    
    public User create(SignupDTO signupDTO);
    
    public boolean verifyPassword(String password, String hashPassword);
    
    public User findByEmail(String email);
    
}
