package com.inscripciones.demo.domain.mapper;

import com.inscripciones.demo.domain.Carrera;
import com.inscripciones.demo.domain.dto.Carrera.CarreraDto;
import com.inscripciones.demo.domain.dto.Carrera.CreateCarreraDto;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;

import java.util.Collections;

public class CarreraMapper {
    public static CarreraDto toCarreraDto(Carrera carrera) {
        return new CarreraDto(
                carrera.getId(),
                carrera.getNombreCarrera(),
                carrera.getUbicacion(),
                carrera.getResponsable(),
                carrera.getIdentificacion(),
                carrera.getEstado(),
                carrera.getFechaCarrera(),
                carrera.getFechaCreacion(),
                carrera.getFechaModificacion()
        );
    }

    public static Carrera toCarrera(CarreraDto CarreraDto) {
        return Carrera.builder()
                .id(CarreraDto.id() != null ? CarreraDto.id() : null)
                .nombreCarrera(CarreraDto.nombreCarrera())
                .ubicacion(CarreraDto.ubicacion())
                .responsable(CarreraDto.responsable())
                .identificacion(CarreraDto.identificacion())
                .estado(CarreraDto.estado())
                .fechaCarrera(CarreraDto.fechaCarrera())
                .fechaCreacion(CarreraDto.fechaCreacion())
                .fechaModificacion(CarreraDto.fechaModificacion())
                .build();
    }

    public static Slice<CarreraDto> toCarrerasSlice(Slice<Carrera> carreras) {
        if (carreras == null) return new SliceImpl<>(Collections.emptyList());
        return carreras.map(CarreraMapper::toCarreraDto);
    }

    public  static  Carrera createCarreraDtoToCarrera(CreateCarreraDto createCarreraDto){
        return Carrera.builder()
                .nombreCarrera(createCarreraDto.nombreCarrera())
                .ubicacion(createCarreraDto.ubicacion())
                .responsable(createCarreraDto.responsable())
                .identificacion(createCarreraDto.identificacion())
                .estado(createCarreraDto.estado())
                .fechaCarrera(createCarreraDto.fechaCarrera())
                .build();
    }

}
