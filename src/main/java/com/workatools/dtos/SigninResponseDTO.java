package com.workatools.dtos;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SigninResponseDTO {
    
    private String token;
    
    private String message;
    
    private boolean isSuccess;
    
}
