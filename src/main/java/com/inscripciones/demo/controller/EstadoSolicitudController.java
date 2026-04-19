package com.inscripciones.demo.controller;

import com.inscripciones.demo.domain.dto.EstadoSolicitudDto;
import com.inscripciones.demo.usecase.interfaces.IEstadoSolicitudUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Slice;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/estadoSolicitud")
public class EstadoSolicitudController {
    private final IEstadoSolicitudUseCase estadoSolicitudUseCase;

    @GetMapping
    public ResponseEntity<Slice<EstadoSolicitudDto>> findAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ){
        return new ResponseEntity<>(estadoSolicitudUseCase.findAll(page,size), HttpStatus.OK);
    }
}
