package com.inscripciones.demo.usecase.interfaces;

import com.inscripciones.demo.domain.EstadoSolicitud;
import com.inscripciones.demo.domain.dto.EstadoSolicitudDto;
import org.springframework.data.domain.Slice;

public interface IEstadoSolicitudUseCase {
    Slice<EstadoSolicitudDto> findAll(int page, int size);

}
