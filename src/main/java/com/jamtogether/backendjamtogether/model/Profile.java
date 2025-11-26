package com.jamtogether.backendjamtogether.model;

import java.util.HashSet; //Anotaciones JPA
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
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "profiles")
public class Profile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Relacion uno a uno con User
    @OneToOne(fetch = FetchType.LAZY) //Opcional
    @JoinColumn(
        name = "user_id", // El nombre de la columna en la tabla 'profiles'
        referencedColumnName= "id", //A que columna apunta en la tabla 'users'
        nullable = false, //Un perfil DEBE tener un usuario
        unique = true //Un usuario solo puede tener un perfil
    )
    private User user;

    @Column(nullable = false, length = 100)
    private String nombrePublico;

    @Column(columnDefinition="TEXT") //Para textos largos
    private String bio;

    @Column(length = 150)
    private String ubicacion;

    @Column(nullable = false)
    private boolean buscandoBanda = true; //por defecto

    @Column(length = 500)
    private String imageUrl;

    @ManyToMany(fetch = FetchType.LAZY) //Relacion muchos a muchos con Instrument
    @JoinTable(
        name = "profile_instruments", //Nombre de la tabla intermedia
        joinColumns = @JoinColumn(name = "profile_id"), //Columna que referencia a Profile
        inverseJoinColumns = @JoinColumn(name = "instrument_id") //Columna del otro lado (Instrument)
    )

    private Set<Instrument> instruments = new HashSet<>(); //Conjunto de instrumentos del perfil

    @ManyToMany(fetch = FetchType.LAZY) //Relacion muchos a muchos con Genre
    @JoinTable(
        name = "profile_genres", 
        joinColumns = @JoinColumn(name = "profile_id"),
        inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    private Set<Genre> genres = new HashSet<>(); //Conjunto de generos del perfil

    //Nuevo getter y setter para genres
    public Set<Genre> getGenres() {
        return genres;
    }
    public void setGenres(Set<Genre> genres) {
        this.genres = genres;
    }

    // Getter y Setter para ImageUrl
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    //Nuevo getter y setter para instruments
    public Set<Instrument> getInstruments() {
        return instruments;
    }

    public void setInstruments(Set<Instrument> instruments) {
        this.instruments = instruments;
    }

  

    // Constructores
    public Profile() {

    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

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


}
