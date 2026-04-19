package com.inscripciones.demo.usecase.interfaces;

import com.inscripciones.demo.domain.dto.TipoDocumentoDto;
import org.springframework.data.domain.Slice;

public interface ITipoDocumentoUseCase {

    Slice<TipoDocumentoDto> findAll(int page, int size);
}
