package com.inscripciones.demo.domain.mapper;

import com.inscripciones.demo.domain.Grupo;
import com.inscripciones.demo.domain.dto.Grupo.CreateGrupoDto;
import com.inscripciones.demo.domain.dto.Grupo.GrupoDto;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;

import java.util.Collections;
import java.util.UUID;

public class GrupoMapper {
    public static GrupoDto toGrupoDto(Grupo grupo) {
        return new GrupoDto(
                grupo.getId().toString(),
                grupo.getNombre(),
                grupo.getCantidadCorredor(),
                grupo.getEstado(),
                grupo.getFechaCreacion(),
                grupo.getFechaModificacion()

                );
    }
    public static Grupo toGrupo(GrupoDto grupoDto) {
        return new Grupo(
                grupoDto.id() != null ? UUID.fromString(grupoDto.id()) : null,
                grupoDto.nombre(),
                grupoDto.cantidadCorredor(),
                grupoDto.estado(),
                grupoDto.fechaCreacion(),
                grupoDto.fechaModificacion()

        );
    }
    public static Slice<GrupoDto> toGruposSlice(Slice<Grupo> grupos) {
        if (grupos == null) return new SliceImpl<>(Collections.emptyList());
        return grupos.map(GrupoMapper::toGrupoDto);
    }
    public static Grupo createGrupoDtoToGrupo(CreateGrupoDto createGrupoDto) {
        return Grupo.builder()
                .nombre(createGrupoDto.nombre())
                .cantidadCorredor(createGrupoDto.cantidadCorredor())
                .build();
    }

}
