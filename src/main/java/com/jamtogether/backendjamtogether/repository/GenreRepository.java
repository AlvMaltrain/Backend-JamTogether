package com.jamtogether.backendjamtogether.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.jamtogether.backendjamtogether.model.Genre;

public interface GenreRepository extends JpaRepository<Genre, Long> {

    //Metodo para buscar un genero por su nombre
    Genre findByNombreGenero(String nombreGenero);
}
