package com.inscripciones.demo.repository;

import com.inscripciones.demo.domain.Corredor;
import com.inscripciones.demo.domain.EstadoSolicitud;
import com.inscripciones.demo.domain.Grupo;
import com.inscripciones.demo.domain.SolicitudGrupo;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import javax.swing.text.html.Option;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface SolicitudGrupoRepository extends JpaRepository<SolicitudGrupo, UUID> {
    boolean existsByCorredorAndGrupo(Corredor corredor, Grupo grupo);
    Optional<SolicitudGrupo> findById(UUID id);
    Slice<SolicitudGrupo> findByCorredor(Corredor corredor, Pageable pageable);
    Slice<SolicitudGrupo> findByCorredorAndEstadoSolicitud(Corredor corredor, EstadoSolicitud estadoSolicitud, Pageable pageable);
    Slice<SolicitudGrupo> findByGrupoAndEstadoSolicitud(Grupo grupo, EstadoSolicitud estadoSolicitud, Pageable pageable);

}
