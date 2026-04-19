package com.inscripciones.demo.usecase;

import com.inscripciones.demo.domain.TipoDocumento;
import com.inscripciones.demo.domain.dto.TipoDocumentoDto;
import com.inscripciones.demo.domain.mapper.TipoDocumentoMapper;
import com.inscripciones.demo.repository.TipoDocumentoRepository;
import com.inscripciones.demo.usecase.interfaces.ITipoDocumentoUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Slf4j
@Service
public class TipoDocumentoUseCase implements ITipoDocumentoUseCase {
    private final TipoDocumentoRepository tipoDocumentoRepository;

    @Override
    public Slice<TipoDocumentoDto> findAll(int page, int size) {
        try {
            Pageable pagination = PageRequest.of(page, size);
            Slice<TipoDocumento> tipoDocumentos = tipoDocumentoRepository.findAll(pagination);
            return TipoDocumentoMapper.toTipoDocumentoSlice(tipoDocumentos);
        } catch (Exception e) {
            log.error("Error encontrando todas los TipoDocumentos. " + e.getMessage());
            throw new RuntimeException("Error encontrando todas los TipoDocumentos. " + e.getMessage());
        }
    }
}
