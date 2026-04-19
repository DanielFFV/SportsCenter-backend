package com.inscripciones.demo.repository;

import com.inscripciones.demo.domain.Carrera;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Repository
public interface CarreraRepository extends JpaRepository<Carrera, UUID> {
    boolean existsByNombreCarreraAndFechaCarrera(String nombreCarrera, Date fechaCarrera);

    Slice<Carrera> findByFechaCarreraAfterAndEstado(Date fecha, Boolean estado, Pageable pageable);
    Slice<Carrera> findByIdNotInAndFechaCarreraAfterAndEstado(List<UUID> ids, Date fechaCarrera, Boolean estado, Pageable pageable);

}
