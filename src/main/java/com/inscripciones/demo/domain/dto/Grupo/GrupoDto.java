package com.inscripciones.demo.domain.dto.Grupo;

import java.sql.Timestamp;

public record GrupoDto(
        String id,
        String nombre,
        Integer cantidadCorredor,
        Boolean estado,
        Timestamp fechaCreacion,
        Timestamp fechaModificacion
) { }

