package com.inscripciones.demo.domain.dto.Carrera;

import java.sql.Timestamp;
import java.util.Date;
import java.util.UUID;

public record CarreraDto (
        UUID id,
        String nombreCarrera,
        String ubicacion,
        String responsable,
        String identificacion,
        Boolean estado,
        Date fechaCarrera,
        Timestamp   fechaCreacion,
        Timestamp fechaModificacion
) {
}
