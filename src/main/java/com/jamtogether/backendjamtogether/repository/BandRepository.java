package com.jamtogether.backendjamtogether.repository;

import java.util.List; //Importa entidad Band
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jamtogether.backendjamtogether.model.Band;

@Repository
public interface BandRepository extends JpaRepository<Band, Long>{

    //Metodo para buscar una banda por su nombre
    Optional<Band> findByNombreBanda(String nombreBanda);

    //Metodo para buscar todas las bandas creadas por un perfil especifico(ID)
    List<Band> findByCreador_Id(Long profileId);

    //Metodo para buscar las bandas que contengan una palabra en su nombre
    List<Band> findByNombreBandaContainingIgnoreCase(String nombre);
}
