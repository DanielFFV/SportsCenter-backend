package com.inscripciones.demo.domain.mapper;

import com.inscripciones.demo.domain.TipoDocumento;
import com.inscripciones.demo.domain.dto.TipoDocumentoDto;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;

import java.util.Collections;
import java.util.UUID;

public class TipoDocumentoMapper {
    public static TipoDocumentoDto toTipoDocumentoDto(TipoDocumento tipoDocumento) {
        return new TipoDocumentoDto(
                tipoDocumento.getId().toString(),
                tipoDocumento.getNombre()
        );
    }

    public static TipoDocumento toTipoDocumento(TipoDocumentoDto tipoDocumentoDto) {
        return new TipoDocumento(
                tipoDocumentoDto.id() != null ? UUID.fromString(tipoDocumentoDto.id()) : null,
                tipoDocumentoDto.nombre()
        );
    }
    public static Slice<TipoDocumentoDto> toTipoDocumentoSlice(Slice<TipoDocumento> tipoDocumentos) {
        if (tipoDocumentos == null) return new SliceImpl<>(Collections.emptyList());
        return tipoDocumentos.map(TipoDocumentoMapper::toTipoDocumentoDto);
    }
}
