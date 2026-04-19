package com.inscripciones.demo.repository;

import com.inscripciones.demo.domain.Grupo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface GrupoRepository extends JpaRepository<Grupo, UUID> {

    Optional<Grupo> findById(UUID id);
    Optional<Grupo> findByNombre(String nombre);
    Boolean existsByNombre(String nombre);
}
