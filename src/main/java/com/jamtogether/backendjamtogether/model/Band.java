package com.jamtogether.backendjamtogether.model;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "bands")
public class Band {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //Relacion Muchos a Uno con Profile
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(
        name = "creador_profile_id", //Nombre de la columna en la tabla bands
        referencedColumnName = "id", //A que columna apunta en la tabla profiles
        nullable = false //Una banda DEBE tener un creador
    )

    private Profile creador; //El perfil que creó la banda

    
    @Column(nullable = false, length = 100)
    private String nombreBanda;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(length = 150)
    private String ubicacion;

    @Column(nullable = false )
    private boolean buscandoMusicos = true; //valor por defecto

    @Column(length = 500)
    private String imageUrl;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
    name = "band_members", //Nombre de la tabla intermedia
    joinColumns = @JoinColumn(name = "band_id"), //Columna que referencia a Band
    inverseJoinColumns = @JoinColumn(name = "profile_id") //Columna del otro lado (Profile)
    )

    private Set<Profile> members = new HashSet<>(); //Conjunto de miembros de la banda

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "band_genres",
        joinColumns = @JoinColumn(name = "band_id"),
        inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    private Set<Genre> genres = new HashSet<>(); //Conjunto de generos de la banda

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "band_seeking_instruments",
        joinColumns = @JoinColumn(name = "band_id"),
        inverseJoinColumns = @JoinColumn(name = "instrument_id")
    )
    private Set<Instrument> seekingInstruments = new HashSet<>(); //Conjunto de instrumentos que la banda busca

    //Getters y Setters para seekingInstruments
    public Set<Instrument> getSeekingInstruments() {
        return seekingInstruments;
    }
    public void setSeekingInstruments(Set<Instrument> seekingInstruments) {
        this.seekingInstruments = seekingInstruments;
    }
    
    //Getters y Setters para genres
    public Set<Genre> getGenres() {
        return genres;
    }

    public void setGenres(Set<Genre> genres) {
        this.genres = genres;
    }

     // Getter y Setter para ImageUrl
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }


    //Getters y Setters para members
    public Set<Profile> getMembers() {
        return members;
    }

    public void setMembers(Set<Profile> members){
        this.members = members;
    }

    //Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Profile getCreador() {
        return creador;
    }

    public void setCreador(Profile creador) {
        this.creador = creador;
    }

    public String getNombreBanda() {
        return nombreBanda;
    }

    public void setNombreBanda(String nombreBanda) {
        this.nombreBanda = nombreBanda;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getUbicacion(){
        return ubicacion;
    }
    
    public void setUbicacion(String ubicacion){
        this.ubicacion = ubicacion;
    }

    public boolean isBuscandoMusicos() {
        return buscandoMusicos;
    }

    public void setBuscandoMusicos(boolean buscandoMusicos) {
        this.buscandoMusicos = buscandoMusicos;
    }

    //Metodo toString
    @Override public String toString() {
        return "Band{" +
                "id=" + id +
                ", nombreBanda='" + nombreBanda + '\'' +
                ", descripcion='" + descripcion + '\'' +
                ", creadorId=" + (creador !=null ? creador.getId() : "null") +
                ", buscandoMusicos=" + buscandoMusicos +
                '}';
    }

}
