package com.inscripciones.demo.domain.dto.Carrera;

import jakarta.validation.constraints.NotNull;

import java.sql.Timestamp;
import java.util.Date;
import java.util.UUID;

public record CreateCarreraDto(
        @NotNull(message = "El campo nombre carrera no puede ser nulo")

        String nombreCarrera,
        @NotNull(message = "El campo ubicacion no puede ser nulo")

        String ubicacion,
        @NotNull(message = "El campo responsable no puede ser nulo")

        String responsable,
        @NotNull(message = "El campo identificacion no puede ser nulo")

        String identificacion,

        Boolean estado,
        @NotNull(message = "El campo fecha Carrera no puede ser nulo")

        Date fechaCarrera
) {
}
