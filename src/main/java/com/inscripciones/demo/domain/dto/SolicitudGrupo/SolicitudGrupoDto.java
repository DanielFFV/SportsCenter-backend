package com.inscripciones.demo.domain.dto.SolicitudGrupo;

import com.inscripciones.demo.domain.dto.CorredorDto;
import com.inscripciones.demo.domain.dto.EstadoSolicitudDto;
import com.inscripciones.demo.domain.dto.Grupo.GrupoDto;

import java.sql.Timestamp;

public record SolicitudGrupoDto(
        String id,
        CorredorDto corredor,
        GrupoDto grupo,
        EstadoSolicitudDto estadoSolicitud,
        Timestamp fechaCreacion,
        Timestamp fechaModificacion

        ) {
}
