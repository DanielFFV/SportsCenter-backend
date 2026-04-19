package com.inscripciones.demo.controller;

import com.inscripciones.demo.domain.dto.TipoDocumentoDto;
import com.inscripciones.demo.usecase.interfaces.ITipoDocumentoUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Slice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/tipoDocumento")
public class TipoDocumentoController {
    private final ITipoDocumentoUseCase tipoDocumentoUseCase;

    @GetMapping
    public ResponseEntity<Slice<TipoDocumentoDto>> findAllTipoDocumentos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return new ResponseEntity<>(tipoDocumentoUseCase.findAll(page, size), HttpStatus.OK);
    }


}
