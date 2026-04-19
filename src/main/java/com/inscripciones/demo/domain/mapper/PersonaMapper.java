package com.inscripciones.demo.domain.mapper;

import com.inscripciones.demo.domain.dto.Persona.CreatePersonaDto;
import com.inscripciones.demo.domain.dto.Persona.PersonaDto;
import com.inscripciones.demo.domain.Persona;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.UUID;

public class PersonaMapper {
    public static PersonaDto toPersonaDto(Persona persona) {

        return new PersonaDto(
                persona.getId() != null ? persona.getId().toString() : null,
                persona.getNombre(),
                persona.getApellido(),
                persona.getDocumento(),
                TipoDocumentoMapper.toTipoDocumentoDto(persona.getTipoDocumento()),
                persona.getEmail(),
                persona.getEstado(),
                persona.getFechaCreacion() != null ? persona.getFechaCreacion().toString() : null,
                persona.getFechaModificacion() != null ? persona.getFechaModificacion().toString() : null
        );
    }
    public static Persona toPersona(PersonaDto personaDto) {

        return new Persona(
                personaDto.id() != null ? UUID.fromString(personaDto.id()) : null,
                personaDto.nombre(),
                personaDto.apellido(),
                personaDto.documento(),
                TipoDocumentoMapper.toTipoDocumento(personaDto.tipoDocumentoUUID()),
                personaDto.email(),
                personaDto.estado(),
                personaDto.fechaCreacion() != null ? Timestamp.valueOf(LocalDateTime.parse(personaDto.fechaCreacion())) : null,
                personaDto.fechaModificacion() != null ? Timestamp.valueOf(LocalDateTime.parse(personaDto.fechaModificacion())) : null
        );

    }
    public static Slice<PersonaDto> toPersonasSlice(Slice<Persona> personas) {
        if (personas == null) return new SliceImpl<>(Collections.emptyList());
        return personas.map(PersonaMapper::toPersonaDto);
    }

    public static Persona createPersonaDtoToPersona(CreatePersonaDto createPersonaDto) {
        return Persona.builder()
                .documento(createPersonaDto.documento())
                .nombre(createPersonaDto.nombre())
                .apellido(createPersonaDto.apellido())
                .email(createPersonaDto.email())

                .build();
    }

}
