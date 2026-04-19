package com.inscripciones.demo.domain.mapper;

import com.inscripciones.demo.domain.RegistroCarrera;
import com.inscripciones.demo.domain.dto.RegistroCarrera.RegistroCarreraDto;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;

import java.util.Collections;

public class RegistroCarreraMapper
{
    public static RegistroCarreraDto toRegistroCarreraDto(RegistroCarrera registroCarrera)
    {
        return new RegistroCarreraDto(
                registroCarrera.getId(),
                CarreraMapper.toCarreraDto(registroCarrera.getCarrera()),
                registroCarrera.getIdentificacion(),
                registroCarrera.getNumeroRegistro(),
                registroCarrera.getFechaRegistro(),
                CorredorMapper.toCorredorDto(registroCarrera.getCorredor()),
                registroCarrera.getGrupo() != null ? registroCarrera.getGrupo().getId() : null, 
                registroCarrera.getEstado(),
                registroCarrera.getFechaCreacion(),
                registroCarrera.getFechaModificacion()

        );
    }
    public static RegistroCarrera toRegistroCarrera(RegistroCarreraDto registroCarreraDto)
    {
        return  new RegistroCarrera(
                registroCarreraDto.id() != null ? registroCarreraDto.id() : null,
                null,
                registroCarreraDto.identificacion(),
                registroCarreraDto.numeroRegistro(),
                registroCarreraDto.fechaRegistro(),
                null,
                null,
                registroCarreraDto.estado(),
                registroCarreraDto.fechaCreacion(),
                registroCarreraDto.fechaModificacion()
        );
    }


    public static Slice<RegistroCarreraDto> toRegistrosCarreraSlice (Slice<RegistroCarrera> registrosCarrera)
    {
        if (registrosCarrera == null) return new SliceImpl<>(Collections.emptyList());
        return registrosCarrera.map(RegistroCarreraMapper::toRegistroCarreraDto);
    }
}
