package com.jamtogether.backendjamtogether.repository; // Asegúrate que el paquete coincida

import java.util.Optional; // Importa tu entidad Profile

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jamtogether.backendjamtogether.model.Profile;

@Repository
public interface ProfileRepository extends JpaRepository<Profile, Long> {

    // Busca un Profile usando el 'user_id' que está dentro del objeto 'user'
    Optional<Profile> findByUser_Id(Long userId);

    // Método para buscar un perfil usando el email del usuario enlazado
    Optional<Profile> findByUser_Email(String email);

}