package com.inscripciones.demo.controller;

import com.inscripciones.demo.domain.dto.RegistroCarrera.CreateRegistroCarreraDto;
import com.inscripciones.demo.domain.dto.RegistroCarrera.RegistroCarreraDto;
import com.inscripciones.demo.domain.dto.RegistroCarrera.RegistroCarreraResponseCreateGrupoDto;
import com.inscripciones.demo.usecase.interfaces.IRegistroCarreraUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Slice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("/registrocarrera")
public class RegistroCarreraController {
    private final IRegistroCarreraUseCase registroCarreraUseCase;

    @GetMapping
    public ResponseEntity<Slice<RegistroCarreraDto>> findAllRegistroCarreras(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return new ResponseEntity<>(registroCarreraUseCase.findAll(page, size), HttpStatus.OK);
    }
    @GetMapping("/carrera/{idCarrera}")
    public ResponseEntity<Slice<RegistroCarreraDto>> findByCarrera(
            @PathVariable String idCarrera,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return new ResponseEntity<>(registroCarreraUseCase.findByCarrera(idCarrera, page, size), HttpStatus.OK);
    }
    @GetMapping("/corredor/{idCorredor}")
    public ResponseEntity<Slice<RegistroCarreraDto>> findByCorredor(
            @PathVariable String idCorredor,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return new ResponseEntity<>(registroCarreraUseCase.findByCorredor(idCorredor, page, size), HttpStatus.OK);
    }
    @GetMapping("/activas/corredor/{idCorredor}")
    public ResponseEntity<Slice<RegistroCarreraDto>> activasFindByCorredor(
            @PathVariable String idCorredor,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return new ResponseEntity<>(registroCarreraUseCase.carrerasActivasByCorredor(idCorredor, page, size), HttpStatus.OK);
    }
    @PostMapping
    public ResponseEntity<RegistroCarreraDto> saveRegistroCarrera(
            @Valid @RequestBody CreateRegistroCarreraDto registroCarreraDto
    ) {
        return new ResponseEntity<>(registroCarreraUseCase.saveRegistroCarrera(registroCarreraDto), HttpStatus.CREATED);
    }
    @PostMapping("/grupo")
    public ResponseEntity<RegistroCarreraResponseCreateGrupoDto> saveRegistroCarreraByGrupo(
            @Valid @RequestBody CreateRegistroCarreraDto registroCarreraDto
    ) {
        return new ResponseEntity<>(registroCarreraUseCase.saveRegistroCarreraPorGrupo(registroCarreraDto), HttpStatus.CREATED);
    }
    @PutMapping("/salirCarrera/{idRegistro}")
    public ResponseEntity<RegistroCarreraDto> salirCarrera(
            @PathVariable String idRegistro
    ) {
        return new ResponseEntity<>(registroCarreraUseCase.salirCarrera(idRegistro), HttpStatus.OK);
    }
}
