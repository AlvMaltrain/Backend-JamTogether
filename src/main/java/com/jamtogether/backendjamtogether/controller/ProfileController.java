package com.jamtogether.backendjamtogether.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jamtogether.backendjamtogether.dto.ProfileRequestDto;
import com.jamtogether.backendjamtogether.dto.ProfileResponseDto;
import com.jamtogether.backendjamtogether.model.Profile;
import com.jamtogether.backendjamtogether.service.ProfileService;

@RestController
@RequestMapping("/api/profiles")
public class ProfileController {

    private final AuthController authController;

    private final ProfileService profileService;

    @Autowired
    public ProfileController(ProfileService profileService, AuthController authController) {
        this.profileService = profileService;
        this.authController = authController;
    }

    // --- ENDPOINT 1: CREAR PERFIL (POST) ---
    @PostMapping 
    public ResponseEntity<?> createProfile(@RequestBody ProfileRequestDto profileDto) {

        try {
            Profile newProfile = profileService.createProfile(profileDto);
            ProfileResponseDto responseDto = ProfileResponseDto.fromEntity(newProfile);

            return ResponseEntity.ok(responseDto);

        } catch (RuntimeException e) {
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    } 

    // --- ENDPOINT 2: OBTENER TODOS LOS PERFILES (GET) ---
    @GetMapping 
    public ResponseEntity<List<ProfileResponseDto>> getAllProfiles() {

        List<Profile> profiles = profileService.getAllProfiles();

        // Mapeamos la lista de entidades Profile a la lista de DTOs seguros
        List<ProfileResponseDto> responseDtos = profiles.stream()
            .map(ProfileResponseDto::fromEntity) 
            .collect(Collectors.toList());

        return ResponseEntity.ok(responseDtos);
    }

    @GetMapping("/{id}") //Se activa con un GET a /api/profiles/id
    public ResponseEntity<ProfileResponseDto> getProfileById(@PathVariable Long id){

        //Obtenemos la entidad
        Profile profile = profileService.getProfileById(id);

        //Mapeamos la entidad Profile al DTO de respuesta seguro
        ProfileResponseDto responseDto = ProfileResponseDto.fromEntity(profile);

        //Devolvemos el DTO
        return ResponseEntity.ok(responseDto);
    }

    @PutMapping("/{id}") //Se activa con un PUT a /api/profiles/id
    public ResponseEntity<?> updateProfile(
        @PathVariable Long id,
        @RequestBody ProfileRequestDto profileDto){

            try {

                //Llama al servicio, el cual maneja la logica de actualizacion y verificacion de dueño.authController
                Profile updatedProfile = profileService.updateProfile(id, profileDto);
                
                //Mapeamos la entidad actualizada al DTO de respuesta seguro
                ProfileResponseDto responseDto = ProfileResponseDto.fromEntity(updatedProfile);

                //Devolvemos el DTO
                return ResponseEntity.ok(responseDto);
            } catch (RuntimeException e) {
                //Capturaramos errores 
                return ResponseEntity
                .status(403) //403 Forbidden
                .body(e.getMessage());
            }
        }
     
} 
