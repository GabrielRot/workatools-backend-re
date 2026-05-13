package com.workatools.services;

import com.workatools.dtos.SignupDTO;
import com.workatools.entities.User;
import com.workatools.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public User create(SignupDTO signupDTO) {
        User user = new User();
        
        user.setName(signupDTO.getName());
        user.setBirthDate(signupDTO.getBirthDate());
        user.setEmail(signupDTO.getEmail());
        user.setPassword(passwordEncoder.encode(signupDTO.getPassword()));
        user.setEnabled(true);
        
        return userRepository.save(user);
    }
    
    @Override
    public boolean verifyPassword(String password, String hashPassword) {
        return passwordEncoder.matches(password, hashPassword);
    }
    
    @Override
    public User findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
}
