package com.inscripciones.demo.usecase;

import com.inscripciones.demo.domain.Corredor;
import com.inscripciones.demo.domain.Persona;
import com.inscripciones.demo.domain.dto.Persona.CreatePersonaDto;
import com.inscripciones.demo.domain.dto.Persona.PersonaDto;
import com.inscripciones.demo.domain.mapper.PersonaMapper;
import com.inscripciones.demo.repository.CorredorRepository;
import com.inscripciones.demo.repository.PersonaRepository;
import com.inscripciones.demo.repository.TipoDocumentoRepository;
import com.inscripciones.demo.usecase.interfaces.IPersonaUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@Service
public class PersonaUseCase implements IPersonaUseCase {
    private final PersonaRepository personaRepository;
    private final TipoDocumentoRepository tipoDocumentoRepository;
    private final CorredorRepository corredorRepository;

    @Override
    public Slice<PersonaDto> findAll(int page, int size) {
        try {
            Pageable pagination = PageRequest.of(page, size);
            Slice<Persona> personas = personaRepository.findAll(pagination);
            return PersonaMapper.toPersonasSlice(personas);
        } catch (Exception e) {
            log.error("Error encontrando todas las Personas. " + e.getMessage());
            throw new RuntimeException("Error encontrando todas las Personas. " + e.getMessage());
        }
    }

    @Override
    public PersonaDto findByTipoYDocumento(UUID tipoDocumentoId, String documento) {
        Optional<Persona> persona =
                personaRepository.findByTipoDocumentoIdAndDocumento(tipoDocumentoId, documento);
        if (persona.isEmpty()) {
            throw new RuntimeException("No se ha encontrado la persona");
        }
        return PersonaMapper.toPersonaDto(persona.get());
    }
    @Override
    public PersonaDto findById(UUID id) {
        Optional<Persona> persona = personaRepository.findById(id);

        if (persona.isEmpty()) {
            throw new RuntimeException("No se ha encontrado la persona");
        }
        return PersonaMapper.toPersonaDto(persona.get());
    }
    @Override
    public PersonaDto savePersona(CreatePersonaDto createPersonaDto) {
        Boolean existPersona = personaRepository.existsByTipoDocumentoIdAndDocumento(
                createPersonaDto.tipoDocumentoUUID(), createPersonaDto.documento()
        );

        if (existPersona) {
            throw new RuntimeException("Ya se encuentra registrada una persona con documento: " + createPersonaDto.documento());
        }
        // Verificar si ya existe una persona con el correo
        Boolean existEmail = personaRepository.existsByEmail(createPersonaDto.email());

        if (existEmail) {
            throw new RuntimeException("Ya se encuentra registrada una persona con el correo: " + createPersonaDto.email());
        }
        // verificar el documento


        if(createPersonaDto.documento().length()<5 || createPersonaDto.documento().length() >11){
            throw new RuntimeException("El número de documento debe tener antre 9 y 11 caracteres");

        }
        Persona persona = PersonaMapper.createPersonaDtoToPersona(createPersonaDto);
        persona.setTipoDocumento(tipoDocumentoRepository.getReferenceById(createPersonaDto.tipoDocumentoUUID()));

        persona = personaRepository.save(persona);
            corredorRepository.save(Corredor.builder().persona(persona).build());

        return PersonaMapper.toPersonaDto(persona);
    }
}
