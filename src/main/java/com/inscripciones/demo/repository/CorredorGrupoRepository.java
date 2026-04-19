package com.inscripciones.demo.repository;

import com.inscripciones.demo.domain.CorredorGrupo;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface CorredorGrupoRepository extends JpaRepository<CorredorGrupo, UUID> {
    Slice<CorredorGrupo> findByGrupoId(UUID grupoId, Pageable pageable);
    CorredorGrupo findByCorredor_Id(UUID corredorId);
    Slice<CorredorGrupo> findByGrupo_Id(UUID grupoId, Pageable pageable);
    Optional<CorredorGrupo> findByCorredorIdAndGrupoId(UUID corredorId, UUID grupoId);
    // para validar si un corredor es el capitan del grupo
    Optional<CorredorGrupo> findByCorredorIdAndGrupoIdAndCapitanTrue(UUID corredorId, UUID grupoId);

    Optional<CorredorGrupo> findByGrupo_IdAndCapitan(UUID grupoId,Boolean capitan);


}
