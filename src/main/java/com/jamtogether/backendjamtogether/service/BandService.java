package com.jamtogether.backendjamtogether.service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.jamtogether.backendjamtogether.dto.BandRequestDto;
import com.jamtogether.backendjamtogether.model.Band;
import com.jamtogether.backendjamtogether.model.Genre;
import com.jamtogether.backendjamtogether.model.Instrument;
import com.jamtogether.backendjamtogether.model.Profile;
import com.jamtogether.backendjamtogether.repository.BandRepository;
import com.jamtogether.backendjamtogether.repository.GenreRepository;
import com.jamtogether.backendjamtogether.repository.InstrumentRepository;
import com.jamtogether.backendjamtogether.repository.ProfileRepository;

@Service
public class BandService {

    private final BandRepository bandRepository;
    private final ProfileRepository profileRepository;
    private final GenreRepository genreRepository;
    private final InstrumentRepository instrumentRepository;

    // Inyectamos las dependencias necesarias
    @Autowired
    public BandService(BandRepository bandRepository, ProfileRepository profileRepository, 
                       GenreRepository genreRepository, InstrumentRepository instrumentRepository) {
        this.bandRepository = bandRepository;
        this.profileRepository = profileRepository;
        this.genreRepository = genreRepository;
        this.instrumentRepository = instrumentRepository;
    }

    // El método auxiliar que creamos en ProfileService
    private String getCurrentUserEmail() {
        
        return (String) org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();
    }

    /**
     * Crea una nueva banda.
     * @param bandDto Los datos de la banda.
     * @return La entidad Band guardada.
     */
    @Transactional
    public Band createBand(BandRequestDto bandDto) {

        // 1. Obtener el email del usuario logueado
        String userEmail = getCurrentUserEmail();

        // 2. Buscar el perfil del creador usando el email
        Profile creadorProfile = profileRepository.findByUser_Email(userEmail)
            .orElseThrow(() -> new RuntimeException("No se puede crear la banda: El usuario no tiene un perfil de músico asociado."));

        // 3. Crear la nueva entidad Band
        Band newBand = new Band();
        newBand.setCreador(creadorProfile); // Enlazamos al creador
        newBand.setNombreBanda(bandDto.getNombreBanda());
        newBand.setDescripcion(bandDto.getDescripcion());
        newBand.setUbicacion(bandDto.getUbicacion());
        newBand.setBuscandoMusicos(bandDto.isBuscandoMusicos());

        newBand.setImageUrl(bandDto.getImageUrl());

        // 4. Buscamos los Géneros por sus IDs
        if (bandDto.getGenreIds() != null) {
            Set<Genre> genres = new HashSet<>(genreRepository.findAllById(bandDto.getGenreIds()));
            newBand.setGenres(genres);
        }

        // 5. Buscamos los Instrumentos Buscados por sus IDs
        if (bandDto.getSeekingInstrumentIds() != null) {
            Set<Instrument> instruments = new HashSet<>(instrumentRepository.findAllById(bandDto.getSeekingInstrumentIds()));
            newBand.setSeekingInstruments(instruments);
        }

        // 6. Guardamos la banda completa
        return bandRepository.save(newBand);
    }

    //Obtiene una lista de todas las bandas
    public List<Band> getAllBands(){
        return bandRepository.findAll();
    }

    //Obtiene una banda por su ID
    public Band getBandById(Long id){
        return bandRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Banda no encontrada con ID: " + id));
    }

    //Actualiza una banda existente, verificando que el usuario logeado sea el creador.
    @Transactional
    public Band updateBand(Long bandId, BandRequestDto bandDto){

        String userEmail = getCurrentUserEmail();
        Band existingBand = getBandById(bandId); 

        //Verificacion de autorizacion
        if (!existingBand.getCreador().getUser().getEmail().equals(userEmail)){
            //Si el email del token no coincide con el email del creador, se niega el acceso
            throw new RuntimeException("Acceso denegado: Solo el creador puede editar esta banda.");
        }

        //Actualizamos los campos
        existingBand.setNombreBanda(bandDto.getNombreBanda());
        existingBand.setDescripcion(bandDto.getDescripcion());
        existingBand.setUbicacion(bandDto.getUbicacion());
        existingBand.setBuscandoMusicos(bandDto.isBuscandoMusicos());

        existingBand.setImageUrl(bandDto.getImageUrl());

        //Actualizamos generos e instrumentos Buscados
        if (bandDto.getGenreIds() != null){
            existingBand.setGenres(new HashSet<>(genreRepository.findAllById(bandDto.getGenreIds())));
        }
        if(bandDto.getSeekingInstrumentIds() != null){
            existingBand.setSeekingInstruments(new HashSet<>(instrumentRepository.findAllById(bandDto.getSeekingInstrumentIds())));
        }

        //Guardamos y devolvemos la banda actualizada
        return bandRepository.save(existingBand);
    }
}