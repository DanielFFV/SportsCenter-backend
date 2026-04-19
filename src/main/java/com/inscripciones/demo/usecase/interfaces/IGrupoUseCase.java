package com.inscripciones.demo.usecase.interfaces;

import com.inscripciones.demo.domain.dto.Grupo.CreateGrupoDto;
import com.inscripciones.demo.domain.dto.Grupo.GrupoDto;
import org.springframework.data.domain.Slice;

public interface IGrupoUseCase {

    Slice<GrupoDto> findAll(int page, int size);

    GrupoDto findById(String id);
    GrupoDto findByNombre(String nombre);
    GrupoDto saveGrupo(CreateGrupoDto createGrupoDto);

}
