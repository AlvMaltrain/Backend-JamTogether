package com.jamtogether.backendjamtogether.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

 // Controlador de prueba para verificar la autenticación
@RestController
@RequestMapping("/api/test")
public class TestController {

    @GetMapping("/hello")
    public ResponseEntity<String> sayHello() {
        // endpoint protegido
        return ResponseEntity.ok("¡Hola, Estás autenticado!");
    }
}