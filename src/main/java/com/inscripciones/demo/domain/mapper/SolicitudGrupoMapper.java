package com.inscripciones.demo.domain.mapper;

import com.inscripciones.demo.domain.SolicitudGrupo;
import com.inscripciones.demo.domain.dto.CorredorDto;
import com.inscripciones.demo.domain.dto.SolicitudGrupo.SolicitudGrupoDto;
import com.inscripciones.demo.domain.dto.SolicitudGrupo.CreateSolicitudGrupoDto;
import com.inscripciones.demo.domain.dto.Grupo.GrupoDto;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;

import java.util.Collections;
import java.util.UUID;

public class SolicitudGrupoMapper {
    public static SolicitudGrupoDto toSolicitudGrupoDto(SolicitudGrupo solicitudGrupo) {

        return new SolicitudGrupoDto(
                solicitudGrupo.getId().toString(),
                CorredorMapper.toCorredorDto(solicitudGrupo.getCorredor()) ,
                GrupoMapper.toGrupoDto(solicitudGrupo.getGrupo()),
                EstadoSolicitudMapper.toEstadoSolicitudDto(solicitudGrupo.getEstadoSolicitud()),
                solicitudGrupo.getFechaCreacion(),
                solicitudGrupo.getFechaModificacion()
                );
    }
    public static SolicitudGrupo toSolicitudGrupo(SolicitudGrupoDto solicitudGrupoDto) {
        return new SolicitudGrupo(
                solicitudGrupoDto.id() != null ? UUID.fromString(solicitudGrupoDto.id()) : null,
                CorredorMapper.toCorredor(solicitudGrupoDto.corredor()),
                GrupoMapper.toGrupo(solicitudGrupoDto.grupo()),
                EstadoSolicitudMapper.toEstadoSolicitud(solicitudGrupoDto.estadoSolicitud()),
                solicitudGrupoDto.fechaCreacion(),
                solicitudGrupoDto.fechaModificacion()
                );
    }
    public static Slice<SolicitudGrupoDto> toSolicitudGruposSlice(Slice<SolicitudGrupo> solicitudGrupos) {
        if (solicitudGrupos == null) return new SliceImpl<>(Collections.emptyList());
        return solicitudGrupos.map(SolicitudGrupoMapper::toSolicitudGrupoDto);
    }

    public static SolicitudGrupo createSolicitudGrupoDtoToSolicitudGrupo(CreateSolicitudGrupoDto createSolicitudGrupoDto, CorredorDto corredorDto, GrupoDto grupoDto) {

        return SolicitudGrupo.builder()
                .corredor(CorredorMapper.toCorredor(corredorDto))
                .grupo(GrupoMapper.toGrupo(grupoDto))
                .build();
    }


}
