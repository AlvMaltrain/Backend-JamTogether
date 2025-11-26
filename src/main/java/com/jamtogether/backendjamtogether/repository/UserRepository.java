package com.jamtogether.backendjamtogether.repository;

import java.util.Optional; //Importa la entidad User

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jamtogether.backendjamtogether.model.User;

@Repository //Le dice a Spring que esto es una pieza bean de repositorio
public interface UserRepository extends JpaRepository<User, Long>{
    //Metodo para buscar un usuario por su email
    Optional<User> findByEmail(String email);

}
