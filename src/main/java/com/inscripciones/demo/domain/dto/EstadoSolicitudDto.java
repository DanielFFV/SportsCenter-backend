package com.inscripciones.demo.domain.dto;


import java.sql.Timestamp;

public record EstadoSolicitudDto(
        String id,
        String titulo,
        Boolean estado,
        Timestamp fechaCreacion,
        Timestamp fechaModificacion
) {
}
