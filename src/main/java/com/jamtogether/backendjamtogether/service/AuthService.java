package com.jamtogether.backendjamtogether.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service; 

import com.jamtogether.backendjamtogether.model.User;
import com.jamtogether.backendjamtogether.repository.UserRepository;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;


    // METODO REGISTER
    public User registerUser(String email, String password) {
        if (userRepository.findByEmail(email).isPresent()) {
            throw new RuntimeException("Error: El email ya está en uso.");
        }
        String encodedPassword = passwordEncoder.encode(password);
        User newUser = new User();
        newUser.setEmail(email);
        newUser.setPasswordHash(encodedPassword);
        return userRepository.save(newUser);
    }

    // METODO LOGIN

    public User loginUser(String email, String password) throws AuthenticationException {
        
        // 1. Buscamos al usuario manualmente
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new AuthenticationException("Error: Email o contraseña incorrectos.") {});

        // 2. Comparamos la contraseña manualmente
        //    (la "papilla" del login vs la "papilla" de la BD)
        if (!passwordEncoder.matches(password, user.getPasswordHash())) {
            // Si no coinciden, lanzamos el mismo error
            throw new AuthenticationException("Error: Email o contraseña incorrectos.") {};
        }

        // 3. Si todo está bien, devolvemos el usuario
        return user;
    }
}