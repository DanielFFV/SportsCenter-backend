package com.inscripciones.demo.repository;

import com.inscripciones.demo.domain.RegistroCarrera;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface RegistroCarreraRepository extends JpaRepository<RegistroCarrera, UUID> {
    Boolean existsByCorredorIdAndCarreraId(UUID corredorId, UUID carreraId);

    Slice<RegistroCarrera> findByCarrera_Id(UUID carreraId, Pageable pageable);
    List<RegistroCarrera> findByCorredor_IdAndCarrera_Id(UUID corredorId, UUID carreraId);
    Slice<RegistroCarrera> findByCorredor_Id(UUID corredorId, Pageable pageable);
    Slice<RegistroCarrera> findByCorredor_IdAndCarrera_FechaCarreraAfterAndEstado(UUID corredorId, Date fecha,Boolean estado, Pageable pageable);

    RegistroCarrera findByCorredor_IdAndCarrera_IdAndEstado(UUID corredorId, UUID carreraId, Boolean estado);
}
