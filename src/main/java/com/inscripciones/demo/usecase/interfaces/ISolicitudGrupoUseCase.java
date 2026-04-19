package com.inscripciones.demo.usecase.interfaces;

import com.inscripciones.demo.domain.dto.SolicitudGrupo.CreateSolicitudGrupoDto;
import com.inscripciones.demo.domain.dto.SolicitudGrupo.SolicitudGrupoDto;
import org.springframework.data.domain.Slice;

import java.util.UUID;

public interface ISolicitudGrupoUseCase {
    Slice<SolicitudGrupoDto> findAll(int page, int size);

    SolicitudGrupoDto saveSolicitudGrupo(CreateSolicitudGrupoDto createSolicitudGrupooDto);
    SolicitudGrupoDto afirmarSolicitudGrupo(String solicitudId);
    SolicitudGrupoDto negarSolicitudGrupo(String solicitudId);

    Slice<SolicitudGrupoDto> findByCorredor(String corredorId);
    Slice<SolicitudGrupoDto> findByGrupoPendientes(String corredorId,int page, int size);

        Slice<SolicitudGrupoDto> findByCorredorPendientes(String corredorId,int page, int size);

    //Slice<SolicitudGrupoDto> findByGrupoId(String grupoId, int page, int size);

}
