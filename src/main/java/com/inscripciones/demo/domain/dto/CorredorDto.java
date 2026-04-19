package com.inscripciones.demo.domain.dto;

import com.inscripciones.demo.domain.dto.Persona.PersonaDto;

import java.sql.Timestamp;

public record CorredorDto(
        String id,
        PersonaDto persona,
        Boolean estado,
        Timestamp fechaCreacion,
        Timestamp fechaModificacion
) {
}
