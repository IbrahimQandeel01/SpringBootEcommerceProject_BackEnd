package com.ecommerce.Ecommerce_Project.service;

import com.ecommerce.Ecommerce_Project.security.request.SignupRequest;
import com.ecommerce.Ecommerce_Project.security.response.MessageResponse;
import org.springframework.http.ResponseEntity;

public interface AuthService {
    ResponseEntity<MessageResponse> register(SignupRequest signUpRequest);
}
