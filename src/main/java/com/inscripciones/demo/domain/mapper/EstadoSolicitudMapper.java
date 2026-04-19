package com.inscripciones.demo.domain.mapper;

import com.inscripciones.demo.domain.EstadoSolicitud;
import com.inscripciones.demo.domain.dto.EstadoSolicitudDto;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;

import java.util.Collections;
import java.util.UUID;

public class EstadoSolicitudMapper {
    public static EstadoSolicitudDto toEstadoSolicitudDto(EstadoSolicitud EstadoSolicitud) {
        return new EstadoSolicitudDto(
                EstadoSolicitud.getId().toString(),
                EstadoSolicitud.getTitulo(),
                EstadoSolicitud.getEstado(),
                EstadoSolicitud.getFechaCreacion(),
                EstadoSolicitud.getFechaModificacion()
        );
    }

    public static EstadoSolicitud toEstadoSolicitud(EstadoSolicitudDto EstadoSolicitudDto) {
        return new EstadoSolicitud(
                EstadoSolicitudDto.id() != null ? UUID.fromString(EstadoSolicitudDto.id()) : null,
                EstadoSolicitudDto.titulo(),
                EstadoSolicitudDto.estado(),
                EstadoSolicitudDto.fechaCreacion(),
                EstadoSolicitudDto.fechaModificacion()
        );
    }
    public static Slice<EstadoSolicitudDto> toEstadoSolicitudSlice(Slice<EstadoSolicitud> EstadoSolicituds) {
        if (EstadoSolicituds == null) return new SliceImpl<>(Collections.emptyList());
        return EstadoSolicituds.map(EstadoSolicitudMapper::toEstadoSolicitudDto);
    }
}
