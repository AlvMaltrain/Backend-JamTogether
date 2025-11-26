package com.jamtogether.backendjamtogether.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "instruments")
public class Instrument {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombreInstrumento;
    
    public Instrument(){

    }

    public Instrument(String nombreInstrumento){
        this.nombreInstrumento = nombreInstrumento;
    }
    
    //Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getnombreInstrumento() {
        return nombreInstrumento;
    }

    public void setnombreInstrumento(String nombreInstrumento) {
        this.nombreInstrumento = nombreInstrumento;
    }
}
