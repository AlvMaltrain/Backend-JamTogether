package com.jamtogether.backendjamtogether.dto;

public class GenreDto {
    private Long id;
    private String nombreGenero; // 

    // --- Getters y Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombreGenero() { return nombreGenero; }
    public void setNombreGenero(String nombreGenero) { this.nombreGenero = nombreGenero; }
}