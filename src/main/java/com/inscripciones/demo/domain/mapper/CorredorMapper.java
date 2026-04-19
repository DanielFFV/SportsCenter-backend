package com.inscripciones.demo.domain.mapper;

import com.inscripciones.demo.domain.Corredor;
import com.inscripciones.demo.domain.Persona;
import com.inscripciones.demo.domain.dto.CorredorDto;
import com.inscripciones.demo.repository.PersonaRepository;
import com.inscripciones.demo.usecase.PersonaUseCase;
import org.springframework.data.domain.Slice;
import org.springframework.data.domain.SliceImpl;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.UUID;

public class CorredorMapper {
    public static CorredorDto toCorredorDto(Corredor corredor) {
        return new CorredorDto(
                corredor.getId() != null ? corredor.getId().toString() : null,
                PersonaMapper.toPersonaDto(corredor.getPersona()),
                corredor.getEstado(),
                corredor.getFechaCreacion(),
                corredor.getFechaModificacion()
        );
    }
    public static Corredor toCorredor(CorredorDto corredorDto, Persona persona) {
        return new Corredor(
                corredorDto.id() != null ? UUID.fromString(corredorDto.id()) : null,
                persona, // Usa el objeto persona que fue pasado
                corredorDto.estado(),
                corredorDto.fechaCreacion(),
                corredorDto.fechaModificacion()
        );
    }

    public static Corredor toCorredor(CorredorDto corredorDto) {
        return toCorredor(corredorDto, null); // Llama al método anterior pasando null como persona
    }
    public static Slice<CorredorDto> toCorredorsSlice(Slice<Corredor> corredors) {
        if (corredors == null) return new SliceImpl<>(Collections.emptyList());
        return corredors.map(CorredorMapper::toCorredorDto);
    }



}
