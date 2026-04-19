package com.inscripciones.demo.usecase;

import com.inscripciones.demo.domain.Corredor;
import com.inscripciones.demo.domain.dto.CorredorDto;
import com.inscripciones.demo.domain.mapper.CorredorMapper;
import com.inscripciones.demo.repository.CorredorRepository;
import com.inscripciones.demo.usecase.interfaces.ICorredorUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@Service
public class CorredorUseCase implements ICorredorUseCase {
    private final CorredorRepository corredorRepository;


    @Override
    public CorredorDto findById(UUID id) {
        Optional<Corredor> corredor = corredorRepository.findById(id);
        if (corredor.isEmpty()) {
            throw new RuntimeException("No se ha encontrado la corredor");
        }
        return CorredorMapper.toCorredorDto(corredor.get());
    }



}
