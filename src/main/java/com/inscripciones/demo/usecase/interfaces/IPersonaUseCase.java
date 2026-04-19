package com.inscripciones.demo.usecase.interfaces;

import com.inscripciones.demo.domain.dto.Persona.CreatePersonaDto;
import com.inscripciones.demo.domain.dto.Persona.PersonaDto;
import org.springframework.data.domain.Slice;

import java.util.UUID;

public interface IPersonaUseCase {
    Slice<PersonaDto> findAll(int page, int size);
    PersonaDto findByTipoYDocumento(UUID tipoDocumentoId, String documento);
    PersonaDto findById(UUID id);
    PersonaDto savePersona(CreatePersonaDto createPersonaDto);
}
