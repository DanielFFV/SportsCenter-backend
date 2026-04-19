package com.inscripciones.demo.controller;

import com.inscripciones.demo.domain.dto.Persona.CreatePersonaDto;
import com.inscripciones.demo.domain.dto.Persona.PersonaDto;
import com.inscripciones.demo.usecase.interfaces.IPersonaUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Slice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RequiredArgsConstructor
@RestController()
@RequestMapping("/personas")
public class PersonaController {
    private final IPersonaUseCase personaUseCase;

    @GetMapping()
    public ResponseEntity<Slice<PersonaDto>> findAllPersonas(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return new ResponseEntity<>(personaUseCase.findAll(page, size), HttpStatus.OK);
    }

    @GetMapping("/tipoDocumento/{tipoDocumento}/{documento}")
    public ResponseEntity<PersonaDto> findByTipoYDocumento(
            @PathVariable UUID tipoDocumento,
            @PathVariable String documento
    ) {
        return new ResponseEntity<>(
                personaUseCase.findByTipoYDocumento(tipoDocumento, documento),
                HttpStatus.OK);
    }
    @PostMapping()
    public ResponseEntity<PersonaDto> savePersona(
            @Valid  @RequestBody CreatePersonaDto createPersonaDto
    ) {
        return new ResponseEntity<>(personaUseCase.savePersona(createPersonaDto), HttpStatus.OK);
    }
    @PostMapping("/savePersonaCorredor")
    public ResponseEntity<PersonaDto> savePersonaCorredor(
        CreatePersonaDto createPersonaDto
    ) {
        return new ResponseEntity<>(personaUseCase.savePersona(createPersonaDto), HttpStatus.OK);
    }


}
