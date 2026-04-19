package com.inscripciones.demo.domain.dto.CorredorGrupo;

import jakarta.validation.constraints.NotNull;

import java.sql.Timestamp;
import java.util.UUID;

public record CreateCorredorGrupoDto(
        @NotNull(message = "El campo corredor no puede ser nulo")

        UUID corredor,
        @NotNull(message = "El campo grupo no puede ser nulo")

        UUID grupo,
        @NotNull(message = "El campo esCapitan no puede ser nulo")

        Boolean esCapitan

) { }

