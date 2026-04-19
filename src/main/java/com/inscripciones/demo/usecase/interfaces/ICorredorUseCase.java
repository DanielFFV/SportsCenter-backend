package com.inscripciones.demo.usecase.interfaces;

import com.inscripciones.demo.domain.dto.CorredorDto;

import java.util.UUID;

public interface ICorredorUseCase {
    CorredorDto findById(UUID id);

}
