package com.jamtogether.backendjamtogether.dto;

public class InstrumentDto {
    private Long id;
    private String nombreInstrumento;

    // --- Getters y Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombreInstrumento() { return nombreInstrumento; }
    public void setNombreInstrumento(String nombreInstrumento) { this.nombreInstrumento = nombreInstrumento; }
}
