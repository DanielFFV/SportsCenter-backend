package com.inscripciones.demo.usecase.interfaces;

import com.inscripciones.demo.domain.dto.Carrera.CarreraDto;
import com.inscripciones.demo.domain.dto.Carrera.CreateCarreraDto;
import org.springframework.data.domain.Slice;

import java.util.UUID;

public interface ICarreraUseCase {
    public Slice<CarreraDto> findAll(int page, int size);
    public CarreraDto findById(UUID id);
    public CarreraDto saveCarrera(CreateCarreraDto createCarreraDto);

    public Slice<CarreraDto> carrerasVigentes(int page, int size);

}
