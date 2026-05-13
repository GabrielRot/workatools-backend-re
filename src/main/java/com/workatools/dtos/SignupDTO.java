package com.workatools.dtos;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class SignupDTO {

    private String name;
    
    private LocalDateTime birthDate;
    
    private String email;
    
    private String password;
    
}
