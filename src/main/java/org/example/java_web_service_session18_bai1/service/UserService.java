package org.example.java_web_service_session18_bai1.service;


import jakarta.validation.Valid;
import org.example.java_web_service_session18_bai1.model.dto.request.UserLoginDTO;
import org.example.java_web_service_session18_bai1.model.dto.request.UserRegisterDTO;
import org.example.java_web_service_session18_bai1.model.entity.User;
import org.example.java_web_service_session18_bai1.repository.UserRepository;
import org.example.java_web_service_session18_bai1.security.jwt.JwtProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.time.LocalDate;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private RoleService roleService;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private JwtProvider jwtProvider;

    public ResponseEntity<?> register(UserRegisterDTO userRegisterDTO) {
        User user = User
                .builder()
                .username(userRegisterDTO.getUsername())
                .password(passwordEncoder.encode(userRegisterDTO.getPassword()))
                .email(userRegisterDTO.getEmail())
                .phone(userRegisterDTO.getPhone())
                .createdAt(LocalDate.now())
                .role(roleService.findRoleByName("USER"))
                .build();
        return new ResponseEntity<>(userRepository.save(user), HttpStatus.CREATED);
    }

    public ResponseEntity<?> login(UserLoginDTO userLoginDTO) {
        User user = userRepository.findByUsername(userLoginDTO.getUsername()).orElse(null);
        if(user == null || !passwordEncoder.matches(userLoginDTO.getPassword(), user.getPassword())){
            return new ResponseEntity<>("Username or password is incorrect", HttpStatus.UNAUTHORIZED);
        }
        return new ResponseEntity<>(jwtProvider.generateJwtToken(user), HttpStatus.OK);
    }
}