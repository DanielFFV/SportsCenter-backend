package com.inscripciones.demo.domain.dto.CorredorGrupo;

import com.inscripciones.demo.domain.dto.CorredorDto;
import com.inscripciones.demo.domain.dto.Grupo.GrupoDto;

import java.sql.Timestamp;

public record CorredorGrupoDto(
        String id,
        CorredorDto corredor,
        GrupoDto grupo,
        Boolean capitan,
        Boolean estado,
        Timestamp fechaCreacion,
        Timestamp fechaModificacion
) { }

