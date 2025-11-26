package com.jamtogether.backendjamtogether.dto;

import java.util.Set;

public class ProfileRequestDto {

    private String nombrePublico;
    private String bio;
    private String ubicacion;
    private boolean buscandoBanda;

    private String imageUrl;

    //Listas de IDs que el frontend enviará
    private Set<Long> instrumentIds;
    private Set<Long> genreIds;

    // --- Getters y Setters ---

    public String getNombrePublico() {
        return nombrePublico;
    }

    public void setNombrePublico(String nombrePublico) {
        this.nombrePublico = nombrePublico;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }

    public boolean isBuscandoBanda() {
        return buscandoBanda;
    }

    public void setBuscandoBanda(boolean buscandoBanda) {
        this.buscandoBanda = buscandoBanda;
    }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public Set<Long> getInstrumentIds() {
        return instrumentIds;
    }

    public void setInstrumentIds(Set<Long> instrumentIds) {
        this.instrumentIds = instrumentIds;
    }

    public Set<Long> getGenreIds() {
        return genreIds;
    }

    public void setGenreIds(Set<Long> genreIds) {
        this.genreIds = genreIds;
    }
}