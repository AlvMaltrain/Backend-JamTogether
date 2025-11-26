package com.jamtogether.backendjamtogether.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jamtogether.backendjamtogether.dto.AuthResponseDto;
import com.jamtogether.backendjamtogether.dto.LoginRequestDto;
import com.jamtogether.backendjamtogether.dto.RegisterRequestDto;
import com.jamtogether.backendjamtogether.model.User;
import com.jamtogether.backendjamtogether.service.AuthService;
import com.jamtogether.backendjamtogether.service.JwtService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    // Inyeccion de servicios SPRING
    @Autowired
    public AuthController(AuthService authService, JwtService jwtService) {
        this.authService = authService;
        this.jwtService = jwtService;
    }
    // --- Fin de la Inyección ---


    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody RegisterRequestDto registerRequestDto) {
        
        try {
            User newUser = authService.registerUser(
                registerRequestDto.getEmail(), 
                registerRequestDto.getPassword() 
            );

            return ResponseEntity.ok("Usuario registrado exitosamente!");
        
        } catch (RuntimeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    //Metodo de Login
    @PostMapping("/login")
    public ResponseEntity<?> loginUser(@RequestBody LoginRequestDto loginRequestDto){

       try {
            User authenticatedUser = authService.loginUser(
                loginRequestDto.getEmail(),
                loginRequestDto.getPassword()
            );

            org.springframework.security.core.userdetails.User userDetails =
                (org.springframework.security.core.userdetails.User) org.springframework.security.core.userdetails.User
                    .withUsername(authenticatedUser.getEmail())
                    .password(authenticatedUser.getPasswordHash())
                    .authorities("USER")
                    .build();

            String token = jwtService.generateToken(userDetails);

            return ResponseEntity.ok(new AuthResponseDto(token));

        } catch (AuthenticationException e) {
            return ResponseEntity
                    .status(401)
                    .body("Error: Email o contraseña incorrectos.");
        }
    }
}