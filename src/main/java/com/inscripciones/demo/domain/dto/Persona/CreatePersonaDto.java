package com.inscripciones.demo.domain.dto.Persona;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record CreatePersonaDto(
        @NotNull(message = "El nombre no puede ser nulo")
        String nombre,

        @NotNull(message = "El apellido no puede ser nulo")
        String apellido,

        @NotNull(message = "El documento no puede ser nulo")
        String documento,

        @NotNull(message = "El UUID del tipo de documento no puede ser nulo")
        UUID tipoDocumentoUUID,

        @NotNull(message = "El email no puede ser nulo")
        @Email(message = "El email debe ser válido")
        String email
) {
}
