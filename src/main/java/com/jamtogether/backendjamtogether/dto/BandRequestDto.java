package com.jamtogether.backendjamtogether.dto;

import java.util.Set;

public class BandRequestDto {

    private String nombreBanda;
    private String descripcion;
    private String ubicacion;
    private boolean buscandoMusicos;

    private String imageUrl;

    // IDs para las relaciones ManyToMany
    private Set<Long> genreIds; // Géneros que toca la banda
    private Set<Long> seekingInstrumentIds; // Instrumentos que busca

    // --- Getters y Setters ---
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
    public Set<Long> getGenreIds() { return genreIds; }
    public void setGenreIds(Set<Long> genreIds) { this.genreIds = genreIds; }
    public Set<Long> getSeekingInstrumentIds() { return seekingInstrumentIds; }
    public void setSeekingInstrumentIds(Set<Long> seekingInstrumentIds) { this.seekingInstrumentIds = seekingInstrumentIds; }
}