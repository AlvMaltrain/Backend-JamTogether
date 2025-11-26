package com.jamtogether.backendjamtogether.dto;

import java.util.Set;
import java.util.stream.Collectors;

import com.jamtogether.backendjamtogether.model.Band;

public class BandResponseDto {

    private Long id;
    private Long creadorProfileId; 
    private String nombreBanda;
    private String descripcion;
    private String ubicacion;
    private boolean buscandoMusicos;

    private String imageUrl;

    // Usamos los DTOs anidados
    private Set<GenreDto> genres;
    private Set<InstrumentDto> seekingInstruments; 

    // --- Getters y Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getCreadorProfileId() { return creadorProfileId; }
    public void setCreadorProfileId(Long creadorProfileId) { this.creadorProfileId = creadorProfileId; }
    public String getNombreBanda() { return nombreBanda; }
    public void setNombreBanda(String nombreBanda) { this.nombreBanda = nombreBanda; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public String getUbicacion() { return ubicacion; }
    public void setUbicacion(String ubicacion) { this.ubicacion = ubicacion; }
    public boolean isBuscandoMusicos() { return buscandoMusicos; }
    public void setBuscandoMusicos(boolean buscandoMusicos) { this.buscandoMusicos = buscandoMusicos; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public Set<GenreDto> getGenres() { return genres; }
    public void setGenres(Set<GenreDto> genres) { this.genres = genres; }
    public Set<InstrumentDto> getSeekingInstruments() { return seekingInstruments; }
    public void setSeekingInstruments(Set<InstrumentDto> seekingInstruments) { this.seekingInstruments = seekingInstruments; }

    // --- Mapper Estático ---
    public static BandResponseDto fromEntity(Band band) {
        BandResponseDto dto = new BandResponseDto();
        dto.setId(band.getId());
        dto.setNombreBanda(band.getNombreBanda());
        dto.setDescripcion(band.getDescripcion());
        dto.setUbicacion(band.getUbicacion());
        dto.setBuscandoMusicos(band.isBuscandoMusicos());

        dto.setImageUrl(band.getImageUrl());

        // Enlazamos con el ID del creador
        if (band.getCreador() != null) {
            dto.setCreadorProfileId(band.getCreador().getId());
        }

        // Convertimos la lista de Entidades a DTOs
        dto.setGenres(band.getGenres().stream().map(genre -> {
            GenreDto genreDto = new GenreDto();
            genreDto.setId(genre.getId());
            genreDto.setNombreGenero(genre.getNombreGenero());
            return genreDto;
        }).collect(Collectors.toSet()));

        dto.setSeekingInstruments(band.getSeekingInstruments().stream().map(instrument -> {
            InstrumentDto instDto = new InstrumentDto();
            instDto.setId(instrument.getId());
            instDto.setNombreInstrumento(instrument.getnombreInstrumento()); 
            return instDto;
        }).collect(Collectors.toSet()));

        return dto;
    }
}