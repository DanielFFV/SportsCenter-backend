package com.inscripciones.demo.repository;

import com.inscripciones.demo.domain.Persona;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;
@Repository
public interface PersonaRepository extends JpaRepository<Persona, UUID> {
    Optional<Persona> findByTipoDocumentoIdAndDocumento(UUID tipoDocumentoId, String documento);
    Optional<Persona> findById(UUID id);
    Optional<Persona> findByEmail(String email);
    Boolean existsByTipoDocumentoIdAndDocumento(UUID tipoDocumentoId, String documento);
    Boolean existsByEmail(String email);

}
