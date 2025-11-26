package com.jamtogether.backendjamtogether;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.jamtogether.backendjamtogether.model.Genre;
import com.jamtogether.backendjamtogether.model.Instrument;
import com.jamtogether.backendjamtogether.repository.GenreRepository;
import com.jamtogether.backendjamtogether.repository.InstrumentRepository;

@SpringBootApplication
public class BackendjamtogetherApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendjamtogetherApplication.class, args);
    }

    //Este bean se ejecuta al inicio de la aplicacion para precargar la base de datos y generos si es que esta vacía
    @Bean
    CommandLineRunner initDatabase(InstrumentRepository instrumentRepository,
                                   GenreRepository genreRepository) {
        
        return args -> {
            //Sembrar instrumentos
            if (instrumentRepository.count() == 0){
                System.out.println("Sembrando instrumentos...");
                Instrument g = new Instrument("Guitarra");
                Instrument b = new Instrument("Bajo");
                Instrument d = new Instrument("Batería");
                Instrument v = new Instrument("Voz");
                Instrument t = new Instrument("Teclado");

                //Los guardamos en la base de datos
                instrumentRepository.saveAll(List.of(g, b, d, v, t));
            }

            //Sembrar generos
            if (genreRepository.count() == 0) {
                System.out.println("Sembrando generos...");
                Genre rock = new Genre("Rock");
                Genre pop = new Genre("Pop");
                Genre blues = new Genre("Blues");
                Genre jazz = new Genre("Jazz");
                Genre metal = new Genre("Metal");

                //Los guardamos en la base de datos
                genreRepository.saveAll(List.of(rock, pop, blues, jazz, metal));
            }
        }; 
    
    } 

} 
														
