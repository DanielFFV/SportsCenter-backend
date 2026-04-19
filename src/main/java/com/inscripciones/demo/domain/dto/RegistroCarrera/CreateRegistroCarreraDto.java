package com.inscripciones.demo.domain.dto.RegistroCarrera;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.sql.Timestamp;
import java.util.Date;
import java.util.UUID;

public record CreateRegistroCarreraDto(
        @NotNull(message = "El campo carrera no puede ser nulo")
        UUID carrera,

        @Min(value = 1, message = "El número de registro debe ser mayor que 0")
        int numeroRegistro,

        @NotNull(message = "El campo corredor no puede ser nulo")
        UUID corredor,

        @NotNull(message = "El campo grupo no puede ser nulo")
        UUID grupo
) {
}
