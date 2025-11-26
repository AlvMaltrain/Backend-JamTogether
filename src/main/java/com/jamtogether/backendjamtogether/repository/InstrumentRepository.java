package com.jamtogether.backendjamtogether.repository;
import org.springframework.data.jpa.repository.JpaRepository;

import com.jamtogether.backendjamtogether.model.Instrument;

public interface InstrumentRepository extends JpaRepository<Instrument,Long > {
    //Metodo para buscar un instrumento por su nombre
    Instrument findByNombreInstrumento(String nombreInstrumento);

}
