package com.inscripciones.demo.usecase;

import com.inscripciones.demo.domain.Grupo;
import com.inscripciones.demo.domain.dto.CorredorDto;
import com.inscripciones.demo.domain.dto.CorredorGrupo.CreateCorredorGrupoDto;
import com.inscripciones.demo.domain.dto.Grupo.CreateGrupoDto;
import com.inscripciones.demo.domain.dto.Grupo.GrupoDto;
import com.inscripciones.demo.domain.mapper.GrupoMapper;
import com.inscripciones.demo.repository.GrupoRepository;
import com.inscripciones.demo.usecase.interfaces.IGrupoUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@Service
public class GrupoUseCase implements IGrupoUseCase {
    private final GrupoRepository grupoRepository;
    private final CorredorGrupoUseCase corredorGrupoUseCase;
    private final CorredorUseCase corredorUseCase;

    @Override
    public Slice<GrupoDto> findAll(int page, int size) {
        try {
            Pageable pagination = PageRequest.of(page, size);
            Slice<Grupo> grupos = grupoRepository.findAll(pagination);
            return GrupoMapper.toGruposSlice(grupos);
        } catch (Exception e) {
            log.error("Error encontrando todos los Grupos. " + e.getMessage());
            throw new RuntimeException("Error encontrando todos los Grupos. " + e.getMessage());
        }
    }

    @Override
    public GrupoDto findById(String idGrupo) {
        try {
            UUID id = UUID.fromString(idGrupo);
            Optional<Grupo> grupo = grupoRepository.findById(id);
            if (grupo.isEmpty()) {
                throw new RuntimeException("No se ha encontrado el Grupo con id: " + id);
            }
            return GrupoMapper.toGrupoDto(grupo.get());
        } catch (Exception e) {
            log.error("Error encontrando el Grupo con id: " + idGrupo + ". " + e.getMessage());
            throw new RuntimeException("Error encontrando el Grupo con id: " + idGrupo + ". " + e.getMessage());
        }
    }
    public GrupoDto findByNombre(String nombre) {
        Optional<Grupo> grupo = grupoRepository.findByNombre(nombre);
        if (grupo.isEmpty()) {
            throw new RuntimeException("No se ha encontrado el Grupo con nombre: " + nombre);
        }
        return GrupoMapper.toGrupoDto(grupo.get());
    }

    @Override
    public GrupoDto saveGrupo(CreateGrupoDto createGrupoDto) {
        Boolean existGrupo = grupoRepository.existsByNombre(createGrupoDto.nombre());
        if (existGrupo) {
            throw new RuntimeException("Ya se encuentra registrado un grupo con nombre: " + createGrupoDto.nombre());
        }
        CorredorDto corredor = corredorUseCase.findById(UUID.fromString(createGrupoDto.corredorCreador()));
        if(corredor == null){
            throw new RuntimeException("No se encuentra registrado el corredor con id: " + createGrupoDto.corredorCreador());

        }
        Grupo grupo = GrupoMapper.createGrupoDtoToGrupo(createGrupoDto);
        grupo = grupoRepository.save(grupo);
        CreateCorredorGrupoDto createCorredorGrupoDto = new CreateCorredorGrupoDto(UUID.fromString(createGrupoDto.corredorCreador()),grupo.getId(),true);
        // Registrar al usuario en el grupo
        corredorGrupoUseCase.saveCorredorGrupo(createCorredorGrupoDto);
        return GrupoMapper.toGrupoDto(grupo);
    }


}
