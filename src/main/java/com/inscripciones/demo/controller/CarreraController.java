package com.inscripciones.demo.controller;

import com.inscripciones.demo.domain.dto.Carrera.CarreraDto;
import com.inscripciones.demo.domain.dto.Carrera.CreateCarreraDto;
import com.inscripciones.demo.usecase.interfaces.ICarreraUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Slice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/carreras")
public class CarreraController {
    private final ICarreraUseCase carreraUseCase;

    @GetMapping()
    public ResponseEntity<Slice<CarreraDto>> findAllCarreras(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return new ResponseEntity<>(carreraUseCase.findAll(page, size), HttpStatus.OK);
    }
    @GetMapping("/vigentes")
    public ResponseEntity<Slice<CarreraDto>> findCarrerasVigentes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return new ResponseEntity<>(carreraUseCase.carrerasVigentes(page, size), HttpStatus.OK);
    }
    @GetMapping("/{id}")
    public ResponseEntity<CarreraDto> findById(
            @PathVariable UUID id
    ) {
        return new ResponseEntity<>(
                carreraUseCase.findById(id),
                HttpStatus.OK);
    }


    @PostMapping()
    public ResponseEntity<CarreraDto> saveCarrera(
            @Valid @RequestBody CreateCarreraDto CarreraDto
    ) {
        return new ResponseEntity<>(carreraUseCase.saveCarrera(CarreraDto), HttpStatus.OK);
    }

}
