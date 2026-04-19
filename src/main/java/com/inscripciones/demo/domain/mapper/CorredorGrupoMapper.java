package com.inscripciones.demo.domain.mapper;

import com.inscripciones.demo.domain.CorredorGrupo;
import com.inscripciones.demo.domain.dto.CorredorDto;
import com.inscripciones.demo.domain.dto.CorredorGrupo.CorredorGrupoDto;
import com.inscripciones.demo.domain.dto.CorredorGrupo.CreateCorredorGrupoDto;
import com.inscripciones.demo.domain.dto.Grupo.GrupoDto;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;

import java.util.Collections;
import java.util.UUID;

public class CorredorGrupoMapper {
    public static CorredorGrupoDto toCorredorGrupoDto(CorredorGrupo corredorGrupo) {
        return new CorredorGrupoDto(
                corredorGrupo.getId().toString(),
                CorredorMapper.toCorredorDto(corredorGrupo.getCorredor()),
                GrupoMapper.toGrupoDto(corredorGrupo.getGrupo()),
                corredorGrupo.getCapitan(),
                corredorGrupo.getEstado(),
                corredorGrupo.getFechaCreacion(),
                corredorGrupo.getFechaModificacion()
                );
    }
    public static CorredorGrupo toCorredorGrupo(CorredorGrupoDto corredorGrupoDto,CorredorDto corredorDto, GrupoDto grupoDto) {
        return new CorredorGrupo(
                corredorGrupoDto.id() != null ? UUID.fromString(corredorGrupoDto.id()) : null,
                CorredorMapper.toCorredor(corredorDto),
                GrupoMapper.toGrupo(grupoDto),
                corredorGrupoDto.capitan(),
                corredorGrupoDto.estado(),
                corredorGrupoDto.fechaCreacion(),
                corredorGrupoDto.fechaModificacion()
                );
    }
    public static Slice<CorredorGrupoDto> toCorredorGruposSlice(Slice<CorredorGrupo> corredorGrupos) {
        if (corredorGrupos == null) return new SliceImpl<>(Collections.emptyList());
        return corredorGrupos.map(CorredorGrupoMapper::toCorredorGrupoDto);
    }

    public static CorredorGrupo createCorredorGrupoDtoToCorredorGrupo(CreateCorredorGrupoDto createCorredorGrupoDto, CorredorDto corredorDto, GrupoDto grupoDto) {
        return CorredorGrupo.builder()
                .corredor(CorredorMapper.toCorredor(corredorDto))
                .grupo(GrupoMapper.toGrupo(grupoDto))
                .capitan(createCorredorGrupoDto.esCapitan())
                .build();
    }


}
