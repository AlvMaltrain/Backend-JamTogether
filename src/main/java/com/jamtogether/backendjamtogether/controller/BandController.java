package com.jamtogether.backendjamtogether.controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jamtogether.backendjamtogether.dto.BandRequestDto;
import com.jamtogether.backendjamtogether.dto.BandResponseDto;
import com.jamtogether.backendjamtogether.model.Band;
import com.jamtogether.backendjamtogether.service.BandService;

@RestController
@RequestMapping("/api/bands")
public class BandController {

    private final BandService bandService;

    @Autowired
    public BandController(BandService bandService) {
        this.bandService = bandService;
    }

    // --- ENDPOINT: CREAR BANDA (POST) ---
    @PostMapping 
    public ResponseEntity<?> createBand(@RequestBody BandRequestDto bandDto) {

        try {
            // 1. Llama al servicio que maneja la lógica y verifica el creador
            Band newBand = bandService.createBand(bandDto);

            // 2. Mapeamos la entidad Band a nuestro DTO de respuesta seguro
            BandResponseDto responseDto = BandResponseDto.fromEntity(newBand);

            // 3. Devolvemos el DTO seguro
            return ResponseEntity.ok(responseDto);

        } catch (RuntimeException e) {
            // 4. Capturamos errores 
            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    // --- ENDPOINT: OBTENER TODAS LAS BANDAS(GET ALL) ---
    @GetMapping
    public ResponseEntity<List<BandResponseDto>> getAllBands() {
        
        List<Band> bands = bandService.getAllBands();

        //Mapeamos la lista de entidades a DTOs seguros
        List<BandResponseDto> responseDtos = bands.stream()
        .map(BandResponseDto::fromEntity)
        .collect(Collectors.toList());

        return ResponseEntity.ok(responseDtos);
    }

    // --- ENDPOINT: OBTENER BANDA POR ID (GET BY ID) ---
    @GetMapping("/{id}") // Se activa con un GET a /api/bands/1
    public ResponseEntity<?> getBandById(@PathVariable Long id){

        try{
            Band band = bandService.getBandById(id);
            BandResponseDto responseDto = BandResponseDto.fromEntity(band);
            return ResponseEntity.ok(responseDto);
        } catch (RuntimeException e){
            return ResponseEntity
                    .status(404)
                    .body(e.getMessage());
        }
    }

    // --- 4. ACTUALIZAR BANDA (PUT) ---
    @PutMapping("/{id}") 
    public ResponseEntity<?> updateBand(
            @PathVariable Long id, 
            @RequestBody BandRequestDto bandDto) {
        try {
            Band updatedBand = bandService.updateBand(id, bandDto);
            BandResponseDto responseDto = BandResponseDto.fromEntity(updatedBand);
            return ResponseEntity.ok(responseDto);
        } catch (RuntimeException e) {
            // 403 Forbidden para "Acceso denegado"
            return ResponseEntity.status(403).body(e.getMessage()); 
        }
    }
}