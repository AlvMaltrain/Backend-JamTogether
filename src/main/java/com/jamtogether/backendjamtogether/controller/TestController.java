package com.jamtogether.backendjamtogether.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/test") // Esta ruta NO es /api/auth
public class TestController {

    @GetMapping("/hello")
    public ResponseEntity<String> sayHello() {
        // endpoint protegido
        return ResponseEntity.ok("¡Hola! ¡Estás autenticado! (El guardia te dejó pasar)");
    }
}