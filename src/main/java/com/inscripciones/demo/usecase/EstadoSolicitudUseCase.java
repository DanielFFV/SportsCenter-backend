package com.inscripciones.demo.usecase;

import com.inscripciones.demo.domain.EstadoSolicitud;
import com.inscripciones.demo.domain.dto.EstadoSolicitudDto;
import com.inscripciones.demo.domain.mapper.EstadoSolicitudMapper;
import com.inscripciones.demo.repository.EstadoSolicitudRepository;
import com.inscripciones.demo.usecase.interfaces.IEstadoSolicitudUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Slf4j
@Service
public class EstadoSolicitudUseCase implements IEstadoSolicitudUseCase {
    private final EstadoSolicitudRepository estadoSolicitudRepository;

    @Override
    public Slice<EstadoSolicitudDto> findAll(int page, int size){
        try {
            Pageable pagination = PageRequest.of(page,size);
            Slice<EstadoSolicitud> estadoSolicitudes = estadoSolicitudRepository.findAll(pagination);
            return EstadoSolicitudMapper.toEstadoSolicitudSlice(estadoSolicitudes);
        }catch (Exception e){
            log.error("Error encontrando todas los Estados . " + e.getMessage());
            throw new RuntimeException("Error encontrando todas los Estados. " + e.getMessage());

        }
    }
}
