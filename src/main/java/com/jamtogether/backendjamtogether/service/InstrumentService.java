package com.jamtogether.backendjamtogether.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jamtogether.backendjamtogether.model.Instrument;
import com.jamtogether.backendjamtogether.repository.InstrumentRepository;

@Service
public class InstrumentService {

    private final InstrumentRepository instrumentRepository;

    @Autowired
    public InstrumentService(InstrumentRepository instrumentRepository) {
        this.instrumentRepository = instrumentRepository;
    }

    /**
     * Obtiene todos los instrumentos del catálogo.
     * @return Una lista de todas las entidades Instrument.
     */
    public List<Instrument> getAllInstruments() {
        // Llamamos al método "findAll" 
        return instrumentRepository.findAll();
    }
}