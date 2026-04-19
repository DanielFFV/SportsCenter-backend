package com.inscripciones.demo.usecase.interfaces;

import com.inscripciones.demo.domain.dto.CorredorGrupo.CorredorGrupoDto;
import com.inscripciones.demo.domain.dto.CorredorGrupo.CreateCorredorGrupoDto;
import org.springframework.data.domain.Slice;

public interface ICorredorGrupoUseCase {
    Slice<CorredorGrupoDto> findAll(int page, int size);

    CorredorGrupoDto saveCorredorGrupo(CreateCorredorGrupoDto createCorredorGrupoDto);

    Slice<CorredorGrupoDto> findByGrupoId(String grupoId, int page, int size);

    CorredorGrupoDto findByCorredorIdAndGrupoId(String corredorId, String grupoId);

    CorredorGrupoDto findCapitanGrupo(String grupoId);
}
