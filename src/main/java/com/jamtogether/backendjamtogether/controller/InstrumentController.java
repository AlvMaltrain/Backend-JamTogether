package com.jamtogether.backendjamtogether.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jamtogether.backendjamtogether.model.Instrument;
import com.jamtogether.backendjamtogether.service.InstrumentService;

@RestController
@RequestMapping("/api/instruments") // 1. URL base para instrumentos
public class InstrumentController {

    private final InstrumentService instrumentService;

    @Autowired
    public InstrumentController(InstrumentService instrumentService) {
        this.instrumentService = instrumentService;
    }

    @GetMapping // 2. Se activa con un GET a /api/instruments
    public ResponseEntity<List<Instrument>> getAllInstruments() {

        // 3. Llama al servicio y devuelve la lista con un 200 OK
        List<Instrument> instruments = instrumentService.getAllInstruments();
        return ResponseEntity.ok(instruments);
    }
}
