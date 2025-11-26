package com.jamtogether.backendjamtogether.model;
import java.time.Instant; //Anotaciones JPA

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;


@Entity //  Le dice a Spring que esta clase es una Entidad (mapeada a una tabla)
@Table(name = "users") //  Le damos el nombre exacto a la tabla en MySql

public class User {
    @Id // Lllave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto incremento
    private Long id;

    @Column(nullable = false, unique = true, length = 100) //Define restricciones de la columna
    private String email;

    @Column(nullable = false)
    private String passwordHash; 

    @Column(nullable = false, updatable = false) //No se puede actualizar una vez creado
    private Instant createdAt;

    @PrePersist // Trigger que se ejecuta antes de guardar un nuevo usuario
    protected void onCreate() {
        this.createdAt = Instant.now(); //Pone la fecha y hora actual

    }

    // Getters y Setters
    public Long getId() {
        return id;
    }  

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }
}
