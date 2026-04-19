package com.inscripciones.demo.controller;

import com.inscripciones.demo.domain.dto.Grupo.CreateGrupoDto;
import com.inscripciones.demo.domain.dto.Grupo.GrupoDto;
import com.inscripciones.demo.usecase.interfaces.IGrupoUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Slice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/grupos")
public class GrupoController {
    private final IGrupoUseCase grupoUseCase;

    @GetMapping
    public ResponseEntity<Slice<GrupoDto>> findAllGrupos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return new ResponseEntity<>(grupoUseCase.findAll(page, size), HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<GrupoDto> findById(
            @PathVariable String id
    ) {
        return new ResponseEntity<>(grupoUseCase.findById(id), HttpStatus.OK);
    }
    @GetMapping("/nombre/{nombre}")
    public ResponseEntity<GrupoDto> findByNombre(
            @PathVariable String nombre
    ) {
        return new ResponseEntity<>(grupoUseCase.findByNombre(nombre), HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<GrupoDto> saveGrupo(
            @Valid @RequestBody CreateGrupoDto createGrupoDto
    ) {
        return new ResponseEntity<>(grupoUseCase.saveGrupo(createGrupoDto), HttpStatus.OK);
    }




}
