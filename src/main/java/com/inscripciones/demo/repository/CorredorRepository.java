package com.inscripciones.demo.repository;

import com.inscripciones.demo.domain.Corredor;
import com.inscripciones.demo.domain.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CorredorRepository extends JpaRepository<Corredor, UUID> {

    Optional<Corredor> findById(UUID id);
    Corredor findByPersonaId(UUID personaId);
}
