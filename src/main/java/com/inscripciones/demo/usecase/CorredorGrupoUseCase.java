package com.inscripciones.demo.usecase;

import com.inscripciones.demo.domain.Corredor;
import com.inscripciones.demo.domain.CorredorGrupo;
import com.inscripciones.demo.domain.Grupo;
import com.inscripciones.demo.domain.dto.CorredorDto;
import com.inscripciones.demo.domain.dto.CorredorGrupo.CorredorGrupoDto;
import com.inscripciones.demo.domain.dto.CorredorGrupo.CreateCorredorGrupoDto;
import com.inscripciones.demo.domain.dto.Grupo.GrupoDto;
import com.inscripciones.demo.domain.mapper.CorredorGrupoMapper;
import com.inscripciones.demo.domain.mapper.CorredorMapper;
import com.inscripciones.demo.domain.mapper.GrupoMapper;
import com.inscripciones.demo.repository.CorredorGrupoRepository;
import com.inscripciones.demo.repository.CorredorRepository;
import com.inscripciones.demo.repository.GrupoRepository;
import com.inscripciones.demo.usecase.interfaces.ICorredorGrupoUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;

import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@Service
public class CorredorGrupoUseCase implements ICorredorGrupoUseCase {
    private final CorredorGrupoRepository corredorGrupoRepository;
    private final GrupoRepository grupoRepository;
    private final CorredorRepository corredorRepository;

    @Override
    public Slice<CorredorGrupoDto> findAll(int page, int size) {
        try {
            Pageable pagination = PageRequest.of(page, size);
            Slice<CorredorGrupo> grupos = corredorGrupoRepository.findAll(pagination);
            return CorredorGrupoMapper.toCorredorGruposSlice(grupos);
        } catch (Exception e) {
            log.error("Error encontrando todos los CorredorGrupos. " + e.getMessage());
            throw new RuntimeException("Error encontrando todos los CorredorGrupos. " + e.getMessage());
        }
    }
    @Override
    public Slice<CorredorGrupoDto> findByGrupoId(String grupoId, int page, int size) {
        try {
            Pageable pagination = PageRequest.of(page, size);
            UUID uuidGrupo = UUID.fromString(grupoId);
            Slice<CorredorGrupo> corredorGrupos = corredorGrupoRepository.findByGrupoId(uuidGrupo, pagination);
            return CorredorGrupoMapper.toCorredorGruposSlice(corredorGrupos);
        } catch (Exception e) {
            log.error("Error encontrando todos los CorredorGrupos. " + e.getMessage());
            throw new RuntimeException("Error encontrando todos los CorredorGrupos. " + e.getMessage());
        }


    }
    @Override
    public CorredorGrupoDto findByCorredorIdAndGrupoId(String corredorId, String grupoId) {
        try {
            UUID uuidCorredor = UUID.fromString(corredorId);
            UUID uuidGrupo = UUID.fromString(grupoId);
            CorredorGrupo corredorGrupo = corredorGrupoRepository.findByCorredorIdAndGrupoId(uuidCorredor, uuidGrupo)
                    .orElseThrow(() -> new RuntimeException("No se encontró el corredor con id: " + corredorId + " en el grupo con id: " + grupoId));
            return CorredorGrupoMapper.toCorredorGrupoDto(corredorGrupo);
        } catch (Exception e) {
            log.error("Error encontrando el CorredorGrupo. " + e.getMessage());
            throw new RuntimeException("Error encontrando el CorredorGrupo. " + e.getMessage());
        }
    }
    @Override
    public CorredorGrupoDto findCapitanGrupo(String grupoId){
        try {
            UUID uuidGrupo = UUID.fromString(grupoId);
            CorredorGrupo corredorGrupo = corredorGrupoRepository.findByGrupo_IdAndCapitan(uuidGrupo, true)
                    .orElseThrow(() -> new RuntimeException("No se encontró el capitan del grupo: " + grupoId ));
            return CorredorGrupoMapper.toCorredorGrupoDto(corredorGrupo);
        } catch (Exception e) {
            log.error("Error encontrando el CorredorGrupo. " + e.getMessage());
            throw new RuntimeException("Error encontrando el CorredorGrupo. " + e.getMessage());
        }
    }
    @Override
    public CorredorGrupoDto saveCorredorGrupo(CreateCorredorGrupoDto createCorredorGrupoDto) {
        Corredor corredor = corredorRepository.findById(createCorredorGrupoDto.corredor())
                .orElseThrow(() -> new RuntimeException("No se encontró el corredor con id: " + createCorredorGrupoDto.corredor()));
        CorredorDto corredorDto = CorredorMapper.toCorredorDto(corredor);

        Grupo grupo = grupoRepository.findById(createCorredorGrupoDto.grupo())
                .orElseThrow(() -> new RuntimeException("No se encontró el grupo con id: " + createCorredorGrupoDto.grupo()));
        GrupoDto grupoDto = GrupoMapper.toGrupoDto(grupo);

        // validaciones para agregar el corredor
        try{
            CorredorGrupoDto corredorGrupoDto = findByCorredorIdAndGrupoId(corredorDto.id(), grupoDto.id());
            if(corredorGrupoDto != null) {
                throw new RuntimeException("El corredor ya se encuentra en el grupo");
            }
        }catch ( Exception e){
            log.error("Error encontrando el CorredorGrupo. " + e.getMessage());
        }

        Slice<CorredorGrupoDto> sliceCorredorGrupoDto = findByGrupoId(grupoDto.id(), 0, 10);
        if(sliceCorredorGrupoDto.getContent().size() >= grupoDto.cantidadCorredor()) {
            throw new RuntimeException("El grupo ya tiene la cantidad máxima de corredores");
        }

        // Se agrega la persona al grupo
        CorredorGrupo corredorGrupo = CorredorGrupoMapper.createCorredorGrupoDtoToCorredorGrupo(createCorredorGrupoDto, corredorDto, grupoDto);
        corredorGrupo.setCorredor(corredor);
        corredorGrupo.setGrupo(grupo);
        corredorGrupoRepository.save(corredorGrupo);

        return CorredorGrupoMapper.toCorredorGrupoDto(corredorGrupo);
    }
    /*
    * @Override
    public PersonaDto savePersona(CreatePersonaDto createPersonaDto) {
        Boolean existPersona = personaRepository.existsByTipoDocumentoIdAndDocumento(
                createPersonaDto.tipoDocumentoUUID(), createPersonaDto.documento()
        );

        if (existPersona) {
            throw new RuntimeException("Ya se encuentra registrada una persona con documento: " + createPersonaDto.documento());
        }
        Persona persona = PersonaMapper.createPersonaDtoToPersona(createPersonaDto);
        persona.setTipoDocumento(tipoDocumentoRepository.getReferenceById(createPersonaDto.tipoDocumentoUUID()));

        persona = personaRepository.save(persona);
            corredorRepository.save(Corredor.builder().persona(persona).build());

        return PersonaMapper.toPersonaDto(persona);
    }
    * */
}
