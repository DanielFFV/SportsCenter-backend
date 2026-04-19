package com.inscripciones.demo.controller;

import com.inscripciones.demo.domain.dto.Persona.PersonaDto;
import com.inscripciones.demo.domain.dto.SolicitudGrupo.SolicitudGrupoDto;
import com.inscripciones.demo.domain.dto.SolicitudGrupo.CreateSolicitudGrupoDto;
import com.inscripciones.demo.usecase.interfaces.ISolicitudGrupoUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Slice;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RequiredArgsConstructor
@RestController
@RequestMapping("/solicitudGrupo")
public class SolicitudGrupoController {
    private final ISolicitudGrupoUseCase solicitudGrupoUseCase;

    @GetMapping
    public ResponseEntity<Slice<SolicitudGrupoDto>> findAllSolicitudGrupos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        return new ResponseEntity<>(solicitudGrupoUseCase.findAll(page, size), HttpStatus.OK);
    }

    @GetMapping("/corredor/pendientes/{corredorId}")
    public ResponseEntity<Slice<SolicitudGrupoDto>> findByTipoYDocumento(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @PathVariable String corredorId

    ) {
        return new ResponseEntity<>(solicitudGrupoUseCase.findByCorredorPendientes(corredorId,page,size), HttpStatus.OK);
    }
    @GetMapping("/grupo/pendientes/{grupoId}")
    public ResponseEntity<Slice<SolicitudGrupoDto>> findByGrupo(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @PathVariable String grupoId

    ) {
        return new ResponseEntity<>(solicitudGrupoUseCase.findByGrupoPendientes(grupoId,page,size), HttpStatus.OK);
    }
    @GetMapping("/corredor/{corredorId}")
    public ResponseEntity<Slice<SolicitudGrupoDto>> findByCorredor(
            @PathVariable String corredorId

    ) {
        return new ResponseEntity<>(solicitudGrupoUseCase.findByCorredor(corredorId), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<SolicitudGrupoDto> SaveSolicitudGrupo(
            @Valid @RequestBody CreateSolicitudGrupoDto createSolicitudGrupoDto) {
        return new ResponseEntity<>(solicitudGrupoUseCase.saveSolicitudGrupo(createSolicitudGrupoDto), HttpStatus.CREATED);
    }

    @PutMapping("/{solicitudId}/negar")
    public ResponseEntity<SolicitudGrupoDto> negarSolicitud(@PathVariable String solicitudId) {
        SolicitudGrupoDto solicitud = solicitudGrupoUseCase.negarSolicitudGrupo(solicitudId);
        return ResponseEntity.ok(solicitud);
    }

    @PutMapping("/{solicitudId}/afirmar")
    public ResponseEntity<SolicitudGrupoDto> afirmarSolicitud(@PathVariable String solicitudId) {
        SolicitudGrupoDto solicitud = solicitudGrupoUseCase.afirmarSolicitudGrupo(solicitudId);
        return ResponseEntity.ok(solicitud);
    }

}
