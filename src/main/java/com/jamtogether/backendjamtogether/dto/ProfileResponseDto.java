package com.jamtogether.backendjamtogether.dto;

import java.util.Set; // Importa tu entidad Profile
import java.util.stream.Collectors;

import com.jamtogether.backendjamtogether.model.Profile;

public class ProfileResponseDto {

    private Long id;
    private Long userId; // Solo el ID del usuario
    private String userEmail; // Solo el email
    private String nombrePublico;
    private String bio;
    private String ubicacion;
    private boolean buscandoBanda;

    private String imageUrl;

    // DTOS creados anteriormente
    private Set<InstrumentDto> instruments;
    private Set<GenreDto> genres;

    // --- Getters y Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getUserEmail() { return userEmail; }
    public void setUserEmail(String userEmail) { this.userEmail = userEmail; }
    public String getNombrePublico() { return nombrePublico; }
    public void setNombrePublico(String nombrePublico) { this.nombrePublico = nombrePublico; }
    public String getBio() { return bio; }
    public void setBio(String bio) { this.bio = bio; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public boolean isBuscandoBanda() { return buscandoBanda; }
    public void setBuscandoBanda(boolean buscandoBanda) { this.buscandoBanda = buscandoBanda; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public Set<InstrumentDto> getInstruments() { return instruments; }
    public void setInstruments(Set<InstrumentDto> instruments) { this.instruments = instruments; }
    public Set<GenreDto> getGenres() { return genres; }
    public void setGenres(Set<GenreDto> genres) { this.genres = genres; }

    /**
     * Método para convertir una Entidad Profile
     * en un DTO de respuesta seguro.
     */
    public static ProfileResponseDto fromEntity(Profile profile) {
        ProfileResponseDto dto = new ProfileResponseDto();
        dto.setId(profile.getId());
        dto.setNombrePublico(profile.getNombrePublico());
        dto.setBio(profile.getBio());
        dto.setUbicacion(profile.getUbicacion());
        dto.setBuscandoBanda(profile.isBuscandoBanda());

        dto.setImageUrl(profile.getImageUrl());

        // Ponemos solo los datos seguros del usuario
        if (profile.getUser() != null) {
            dto.setUserId(profile.getUser().getId());
            dto.setUserEmail(profile.getUser().getEmail());
        }

        // Convertimos la lista de Entidades Instrument en DTOs Instrument
        dto.setInstruments(profile.getInstruments().stream().map(instrument -> {
            InstrumentDto instDto = new InstrumentDto();
            instDto.setId(instrument.getId());
            instDto.setNombreInstrumento(instrument.getnombreInstrumento()); // nombre de la variable instrumento
            return instDto;
        }).collect(Collectors.toSet()));

        // Convertimos la lista de Entidades Genre en DTOs Genre
        dto.setGenres(profile.getGenres().stream().map(genre -> {
            GenreDto genreDto = new GenreDto();
            genreDto.setId(genre.getId());
            genreDto.setNombreGenero(genre.getNombreGenero()); // nombre de la variable genre
            return genreDto;
        }).collect(Collectors.toSet()));

        return dto;
    }
}
