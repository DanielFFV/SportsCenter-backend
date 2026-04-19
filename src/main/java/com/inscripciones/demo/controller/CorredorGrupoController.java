package com.inscripciones.demo.controller;

import com.inscripciones.demo.domain.dto.CorredorGrupo.CorredorGrupoDto;
import com.inscripciones.demo.domain.dto.CorredorGrupo.CreateCorredorGrupoDto;
import com.inscripciones.demo.usecase.interfaces.ICorredorGrupoUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Slice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/corredorgrupo")
public class CorredorGrupoController {
    private final ICorredorGrupoUseCase corredorGrupoUseCase;

    @GetMapping
    public ResponseEntity<Slice<CorredorGrupoDto>> findAllCorredorGrupos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return new ResponseEntity<>(corredorGrupoUseCase.findAll(page, size), HttpStatus.OK);
    }
    @GetMapping("/grupo/{grupoId}")
    public ResponseEntity<Slice<CorredorGrupoDto>> findByGrupoId(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @PathVariable String grupoId
    ) {
        return new ResponseEntity<>(corredorGrupoUseCase.findByGrupoId(grupoId, page, size), HttpStatus.OK);
    }
    @GetMapping("/grupo/capitan/{grupoId}")
    public ResponseEntity<CorredorGrupoDto> findByCapitanGrupoId(

            @PathVariable String grupoId
    ) {
        return new ResponseEntity<>(corredorGrupoUseCase.findCapitanGrupo(grupoId), HttpStatus.OK);
    }
    @GetMapping("/corredor/{corredorId}/grupo/{grupoId}")
    public ResponseEntity<CorredorGrupoDto> findByCorredorIdAndGrupoId(
            @PathVariable String corredorId,
            @PathVariable String grupoId
    ) {
        return new ResponseEntity<>(corredorGrupoUseCase.findByCorredorIdAndGrupoId(corredorId, grupoId), HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<CorredorGrupoDto> saveCorredorGrupo(
            @Valid @RequestBody CreateCorredorGrupoDto createCorredorGrupoDto) {
        return new ResponseEntity<>(corredorGrupoUseCase.saveCorredorGrupo(createCorredorGrupoDto), HttpStatus.CREATED);
    }




}
