package com.inscripciones.demo.repository;

import com.inscripciones.demo.domain.EstadoSolicitud;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface EstadoSolicitudRepository extends JpaRepository<EstadoSolicitud, UUID> {

    // Método para buscar el estado por título
    EstadoSolicitud findByTitulo(String titulo);
}