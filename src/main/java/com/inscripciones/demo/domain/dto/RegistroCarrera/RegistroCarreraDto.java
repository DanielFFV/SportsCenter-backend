package com.inscripciones.demo.domain.dto.RegistroCarrera;

import com.inscripciones.demo.domain.dto.Carrera.CarreraDto;
import com.inscripciones.demo.domain.dto.CorredorDto;

import java.sql.Timestamp;
import java.util.UUID;

public record RegistroCarreraDto(
        UUID id,
        CarreraDto carrera,
        String identificacion,
        int numeroRegistro,
        Timestamp fechaRegistro,
        CorredorDto corredor,
        UUID grupo,
        Boolean estado,
        Timestamp fechaCreacion,
        Timestamp fechaModificacion
) {
}
