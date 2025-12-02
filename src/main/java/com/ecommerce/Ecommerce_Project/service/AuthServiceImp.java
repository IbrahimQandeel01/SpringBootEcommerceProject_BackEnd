package com.ecommerce.Ecommerce_Project.service;

import com.ecommerce.Ecommerce_Project.repository.RoleRepo;
import com.ecommerce.Ecommerce_Project.model.AppRole;
import com.ecommerce.Ecommerce_Project.model.Role;
import com.ecommerce.Ecommerce_Project.model.User;
//import com.ecommerce.Ecommerce_Project.payload.AuthenticationResult;
//import com.ecommerce.Ecommerce_Project.payload.UserDTO;
//import com.ecommerce.Ecommerce_Project.payload.UserResponse;
import com.ecommerce.Ecommerce_Project.repository.RoleRepo;
import com.ecommerce.Ecommerce_Project.repository.UserRepository;
import com.ecommerce.Ecommerce_Project.security.jwt.JwtUtils;
import com.ecommerce.Ecommerce_Project.security.request.LoginRequest;
import com.ecommerce.Ecommerce_Project.security.request.SignupRequest;
import com.ecommerce.Ecommerce_Project.security.response.MessageResponse;
import com.ecommerce.Ecommerce_Project.security.response.UserInfoResponse;
import com.ecommerce.Ecommerce_Project.security.services.UserDetailsImpl;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
public class AuthServiceImp implements AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    JwtUtils jwtUtils;

    @Autowired
    UserRepository userRepository;

    @Autowired
    RoleRepo roleRepo;

    @Autowired
    PasswordEncoder encoder;

    @Autowired
    ModelMapper modelMapper;

    @Override
    public ResponseEntity<MessageResponse> register(SignupRequest signUpRequest) {
        if (userRepository.existsByUserName(signUpRequest.getUsername())) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Username is already taken!"));
        }

        if (userRepository.existsByEmail(signUpRequest.getEmail())) {
            return ResponseEntity.badRequest().body(new MessageResponse("Error: Email is already in use!"));
        }

        // Create new user's account
        User user = new User(signUpRequest.getUsername(),
                signUpRequest.getEmail(),
                encoder.encode(signUpRequest.getPassword()));

        Set<String> strRoles = signUpRequest.getRole();
        Set<Role> roles = new HashSet<>();

        if (strRoles == null) {
            Role userRole = roleRepo.findByRoleName(AppRole.ROLE_USER)
                    .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
            roles.add(userRole);
        } else {
            strRoles.forEach(role -> {
                switch (role) {
                    case "admin":
                        Role adminRole = roleRepo.findByRoleName(AppRole.ROLE_ADMIN)
                                .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
                        roles.add(adminRole);

                        break;
                    case "seller":
                        Role modRole = roleRepo.findByRoleName(AppRole.ROLE_SELLER)
                                .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
                        roles.add(modRole);

                        break;
                    default:
                        Role userRole = roleRepo.findByRoleName(AppRole.ROLE_USER)
                                .orElseThrow(() -> new RuntimeException("Error: Role is not found."));
                        roles.add(userRole);
                }
            });
        }

        user.setRoles(roles);
        userRepository.save(user);
        return ResponseEntity.ok(new MessageResponse("User registered successfully!"));
    }
}
