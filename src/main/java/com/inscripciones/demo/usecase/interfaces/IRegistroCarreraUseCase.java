package com.inscripciones.demo.usecase.interfaces;

import com.inscripciones.demo.domain.dto.RegistroCarrera.CreateRegistroCarreraDto;
import com.inscripciones.demo.domain.dto.RegistroCarrera.RegistroCarreraDto;
import com.inscripciones.demo.domain.dto.RegistroCarrera.RegistroCarreraResponseCreateGrupoDto;
import org.springframework.data.domain.Slice;

public interface IRegistroCarreraUseCase {

    Slice<RegistroCarreraDto> findAll(int page, int size);

    Slice<RegistroCarreraDto> findByCarrera(String idCarrera,int page, int size);

    Slice<RegistroCarreraDto> findByCorredor(String idCorredor,int page, int size);
    Slice<RegistroCarreraDto> carrerasActivasByCorredor(String idCorredor,int page, int size);
    RegistroCarreraDto saveRegistroCarrera(CreateRegistroCarreraDto registroCarreraDto);
    RegistroCarreraResponseCreateGrupoDto saveRegistroCarreraPorGrupo(CreateRegistroCarreraDto registroCarreraDto);


    RegistroCarreraDto salirCarrera(String idRegistroCarrera);

    }
