package com.jamtogether.backendjamtogether.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jamtogether.backendjamtogether.dto.ProfileRequestDto;
import com.jamtogether.backendjamtogether.model.Genre;
import com.jamtogether.backendjamtogether.model.Instrument;
import com.jamtogether.backendjamtogether.model.Profile;
import com.jamtogether.backendjamtogether.model.User;
import com.jamtogether.backendjamtogether.repository.GenreRepository;
import com.jamtogether.backendjamtogether.repository.InstrumentRepository;
import com.jamtogether.backendjamtogether.repository.ProfileRepository;
import com.jamtogether.backendjamtogether.repository.UserRepository;

@Service
public class ProfileService {

    private final ProfileRepository profileRepository;
    private final UserRepository userRepository;
    private final InstrumentRepository instrumentRepository;
    private final GenreRepository genreRepository;

    @Autowired
    public ProfileService(ProfileRepository profileRepository, 
                          UserRepository userRepository, 
                          InstrumentRepository instrumentRepository, 
                          GenreRepository genreRepository) {
        this.profileRepository = profileRepository;
        this.userRepository = userRepository;
        this.instrumentRepository = instrumentRepository;
        this.genreRepository = genreRepository;
    }

    // --- CREAR PERFIL (POST) ---
    @Transactional
    public Profile createProfile(ProfileRequestDto profileDto) {
        
        String userEmail = getCurrentUserEmail();
        User user = userRepository.findByEmail(userEmail)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (profileRepository.findByUser_Id(user.getId()).isPresent()) {
            throw new RuntimeException("Este usuario ya tiene un perfil creado");
        }

        Profile newProfile = new Profile();
        newProfile.setUser(user);
        newProfile.setNombrePublico(profileDto.getNombrePublico());
        newProfile.setBio(profileDto.getBio());
        newProfile.setUbicacion(profileDto.getUbicacion());
        newProfile.setBuscandoBanda(profileDto.isBuscandoBanda());

        newProfile.setImageUrl(profileDto.getImageUrl());

        if (profileDto.getInstrumentIds() != null) {
            Set<Instrument> instruments = new HashSet<>(instrumentRepository.findAllById(profileDto.getInstrumentIds()));
            newProfile.setInstruments(instruments);
        }

        if (profileDto.getGenreIds() != null) {
            Set<Genre> genres = new HashSet<>(genreRepository.findAllById(profileDto.getGenreIds()));
            newProfile.setGenres(genres);
        }

        return profileRepository.save(newProfile);
    }
    
    // --- OBTENER TODOS LOS PERFILES (GET ALL) ---
    public List<Profile> getAllProfiles(){
        return profileRepository.findAll();
    }

    // --- OBTENER PERFIL POR ID (GET BY ID) ---
    public Profile getProfileById(Long id){
        return profileRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Perfil no encontrado con ID: " + id));
    }

    // ---  ACTUALIZAR PERFIL (PUT) ---
    @Transactional
    public Profile updateProfile(Long profileId, ProfileRequestDto profileDto){

        String userEmail = getCurrentUserEmail();
        Profile existingProfile = getProfileById(profileId);

        // Verficacion de autorizacion
        if (!existingProfile.getUser().getEmail().equals(userEmail)) {
            throw new RuntimeException("Acceso denegado: No tienes permiso para editar este perfil.");
        }
        
        // Actualizamos los campos
        existingProfile.setNombrePublico(profileDto.getNombrePublico());
        existingProfile.setBio(profileDto.getBio());
        existingProfile.setUbicacion(profileDto.getUbicacion());
        existingProfile.setBuscandoBanda(profileDto.isBuscandoBanda());

        existingProfile.setImageUrl(profileDto.getImageUrl());

        // Actualizamos Instrumentos y Generos
        if(profileDto.getInstrumentIds() != null){
            existingProfile.setInstruments(new HashSet<>(instrumentRepository.findAllById(profileDto.getInstrumentIds())));
        }
        if(profileDto.getGenreIds() != null) {
            existingProfile.setGenres(new HashSet<>(genreRepository.findAllById(profileDto.getGenreIds())));
        }

        // Guardamos y devolvemos el perfil actualizado 
        return profileRepository.save(existingProfile);
    }

    // --- MÉTODO AUXILIAR DE SEGURIDAD ---
    private String getCurrentUserEmail() {
        Object principal = SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if (principal instanceof UserDetails) {
            return ((UserDetails) principal).getUsername();
        } else {
            return principal.toString();
        }
    }
}