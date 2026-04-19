package com.inscripciones.demo.domain.dto.Grupo;

import com.inscripciones.demo.domain.dto.Persona.PersonaDto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record CreateGrupoDto(
        @NotNull(message = "El nombre no puede ser nulo")
        String nombre,
        @Min(value = 1, message = "El número de registro debe ser mayor que 0")
        Integer cantidadCorredor,

        @NotNull(message = "El usuario creador es necesario")
        String corredorCreador

) {
}
