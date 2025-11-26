package com.jamtogether.backendjamtogether.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jamtogether.backendjamtogether.model.Genre;
import com.jamtogether.backendjamtogether.service.GenreService;

@RestController
@RequestMapping("/api/genres") // 1. URL base para géneros
public class GenreController {

    private final GenreService genreService;

    @Autowired
    public GenreController(GenreService genreService) {
        this.genreService = genreService;
    }

    @GetMapping // 2. Se activa con un GET a /api/genres
    public ResponseEntity<List<Genre>> getAllGenres() {

        // 3. Llama al servicio y devuelve la lista
        List<Genre> genres = genreService.getAllGenres();
        return ResponseEntity.ok(genres);
    }
}