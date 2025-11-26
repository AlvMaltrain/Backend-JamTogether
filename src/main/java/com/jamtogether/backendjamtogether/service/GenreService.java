package com.jamtogether.backendjamtogether.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jamtogether.backendjamtogether.model.Genre;
import com.jamtogether.backendjamtogether.repository.GenreRepository;

@Service
public class GenreService {

    private final GenreRepository genreRepository;

    @Autowired
    public GenreService(GenreRepository genreRepository) {
        this.genreRepository = genreRepository;
    }

    /**
     * Obtiene todos los géneros del catálogo.
     * @return Una lista de todas las entidades Genre.
     */
    public List<Genre> getAllGenres() {
        return genreRepository.findAll();
    }
}