package com.inscripciones.demo.domain.dto.SolicitudGrupo;

import jakarta.validation.constraints.NotNull;

import java.sql.Timestamp;
import java.util.UUID;

public record CreateSolicitudGrupoDto(
        @NotNull(message = "El campo corredor no puede ser nulo")

        UUID corredor,
        @NotNull(message = "El campo grupo no puede ser nulo")

        UUID grupo


) { }

