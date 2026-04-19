package com.inscripciones.demo.domain.dto.Persona;

import com.inscripciones.demo.domain.dto.TipoDocumentoDto;

import java.util.UUID;

public record PersonaDto(
        String id,
        String nombre,
        String apellido,
        String documento,
        TipoDocumentoDto tipoDocumentoUUID,
        String email,
        Boolean estado,
        String fechaCreacion,
        String fechaModificacion

) {
}

