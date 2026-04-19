package com.inscripciones.demo.usecase;

import com.inscripciones.demo.domain.*;
import com.inscripciones.demo.domain.dto.RegistroCarrera.CreateRegistroCarreraDto;
import com.inscripciones.demo.domain.dto.RegistroCarrera.RegistroCarreraDto;
import com.inscripciones.demo.domain.dto.RegistroCarrera.RegistroCarreraResponseCreateGrupoDto;
import com.inscripciones.demo.domain.mapper.CarreraMapper;
import com.inscripciones.demo.domain.mapper.CorredorMapper;
import com.inscripciones.demo.domain.mapper.RegistroCarreraMapper;
import com.inscripciones.demo.repository.*;
import com.inscripciones.demo.usecase.interfaces.IRegistroCarreraUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@Service
public class RegistroCarreraUseCase implements IRegistroCarreraUseCase {
    private final RegistroCarreraRepository registroCarreraRepository;
    private final CarreraRepository carreraRepository;
    private final CorredorRepository corredorRepository;
    private final GrupoRepository grupoRepository;
    private final CorredorGrupoRepository corredorGrupoRepository;
    @Override
    public Slice<RegistroCarreraDto> findAll(int page, int size) {
        try {
            Pageable pagination = PageRequest.of(page, size);
            Slice<RegistroCarrera> registrosCarrera = registroCarreraRepository.findAll(pagination);
            return RegistroCarreraMapper.toRegistrosCarreraSlice(registrosCarrera);
        }catch (Exception e) {
            log.error("Error encontrando todos los registros de carrera. " + e.getMessage());
            throw new RuntimeException("Error encontrando todos los registros de carrera. " + e.getMessage());
        }
    }
    @Override
    public Slice<RegistroCarreraDto> findByCarrera(String idCarrera,int page,int size){
        try {
            Pageable pagination = PageRequest.of(page, size);
            UUID carreraUuid = UUID.fromString(idCarrera);
            Slice<RegistroCarrera> registrosCarrera = registroCarreraRepository.findByCarrera_Id(carreraUuid, pagination);
            return RegistroCarreraMapper.toRegistrosCarreraSlice(registrosCarrera);
        }catch (Exception e) {
            log.error("Error encontrando todos los registros de carrera. "+idCarrera + e.getMessage());
            throw new RuntimeException("Error encontrando todos los registros de carrera. "+idCarrera + e.getMessage());
        }
    }
    @Override
    public Slice<RegistroCarreraDto> findByCorredor(String idCorredor,int page,int size){
        try {
            Pageable pagination = PageRequest.of(page, size);
            UUID corredorUuid = UUID.fromString(idCorredor);
            Slice<RegistroCarrera> registrosCarrera = registroCarreraRepository.findByCorredor_Id(corredorUuid, pagination);
            return RegistroCarreraMapper.toRegistrosCarreraSlice(registrosCarrera);
        }catch (Exception e) {
            log.error("Error encontrando todos los registros de carrera. "+idCorredor + e.getMessage());
            throw new RuntimeException("Error encontrando todos los registros de carrera. "+idCorredor + e.getMessage());
        }
    }
    @Override
    public Slice<RegistroCarreraDto> carrerasActivasByCorredor(String idCorredor,int page,int size){
        try {
            Pageable pagination = PageRequest.of(page, size);
            UUID corredorUuid = UUID.fromString(idCorredor);

            // Usar la fecha actual para filtrar
            Date hoy = new Date();

            // Obtener registros de carreras con fecha de carrera a partir de hoy
            Slice<RegistroCarrera> registrosCarrera = registroCarreraRepository
                    .findByCorredor_IdAndCarrera_FechaCarreraAfterAndEstado(corredorUuid, hoy, true, pagination);


            return RegistroCarreraMapper.toRegistrosCarreraSlice(registrosCarrera);
        } catch (Exception e) {
            log.error("Error encontrando todos los registros de carrera. " + idCorredor + " " + e.getMessage());
            throw new RuntimeException("Error encontrando todos los registros de carrera. " + idCorredor + " " + e.getMessage());
        }
    }
    @Override
    public RegistroCarreraDto saveRegistroCarrera(CreateRegistroCarreraDto registroCarreraDto) {

        RegistroCarrera registrosExistentes = registroCarreraRepository.findByCorredor_IdAndCarrera_IdAndEstado(
                registroCarreraDto.corredor(), registroCarreraDto.carrera(), true
        );

        if (registrosExistentes != null) {
            throw new RuntimeException("Ya se encuentra registrado el corredor en la carrera");
        }

        // Obtener las entidades relacionadas desde la base de datos
        Carrera carrera = carreraRepository.findById(registroCarreraDto.carrera())
                .orElseThrow(() -> new RuntimeException("Carrera no encontrada"));

        Corredor corredor = corredorRepository.findById(registroCarreraDto.corredor())
                .orElseThrow(() -> new RuntimeException("Corredor no encontrado"));
        Grupo grupo = null;

        if(registroCarreraDto.grupo() != null){
            grupo = grupoRepository.findById(registroCarreraDto.grupo())
                    .orElseThrow(() -> new RuntimeException("Grupo no encontrado"));

        }
        long numeroCarrera = findByCarrera(registroCarreraDto.carrera().toString(), 0, 1).getNumberOfElements() + 1;
        if (registroCarreraDto.grupo() != null) {
            grupo = grupoRepository.findById(registroCarreraDto.grupo())
                    .orElseThrow(() -> new RuntimeException("Grupo no encontrado"));
        }

        // Crear la entidad RegistroCarrera con las entidades gestionadas
        RegistroCarrera registroCarrera = RegistroCarrera.builder()
                .carrera(carrera) // Cambiar a carrera en lugar de carreraId
                .identificacion(carrera.getIdentificacion()) // Asignar identificacion desde la carrera
                .numeroRegistro((int) numeroCarrera)
                .corredor(corredor) // Cambiar a corredor en lugar de corredorId
                .grupo(grupo)
                .build();

        // Guardar el nuevo registro
        registroCarrera = registroCarreraRepository.save(registroCarrera);

        // Retornar el DTO convertido
        return RegistroCarreraMapper.toRegistroCarreraDto(registroCarrera);
    }
    @Override
    public RegistroCarreraResponseCreateGrupoDto saveRegistroCarreraPorGrupo(CreateRegistroCarreraDto registroCarreraDto) {
        try {
            Corredor capitan = corredorRepository.findById(registroCarreraDto.corredor())
                    .orElseThrow(() -> new RuntimeException("Capitan no encontrado"));
            Carrera carrera = carreraRepository.findById(registroCarreraDto.carrera())
                    .orElseThrow(() -> new RuntimeException("Carrera no encontrada"));
            Grupo grupo = grupoRepository.findById(registroCarreraDto.grupo())
                        .orElseThrow(() -> new RuntimeException("Grupo no encontrado"));


            boolean esCapitan = corredorGrupoRepository.findByCorredorIdAndGrupoIdAndCapitanTrue(capitan.getId(), grupo.getId()).isPresent();
            if(esCapitan){
                Pageable pageable = Pageable.unpaged();
                Slice<CorredorGrupo> corredorGrupos = corredorGrupoRepository.findByGrupoId(registroCarreraDto.grupo(),pageable);
                List<RegistroCarreraDto> registrosCreados = new ArrayList<>();

                for (CorredorGrupo corredorGrupo : corredorGrupos) {
                    RegistroCarrera registrosExistentes = registroCarreraRepository.findByCorredor_IdAndCarrera_IdAndEstado(
                            corredorGrupo.getCorredor().getId(), registroCarreraDto.carrera(), true
                    );
                    if(registrosExistentes == null){
                        long numeroCarrera = findByCarrera(registroCarreraDto.carrera().toString(), 0, 1).getNumberOfElements() + 1;
                        RegistroCarrera registroCarrera = RegistroCarrera.builder()
                                .carrera(carrera)
                                .identificacion(carrera.getIdentificacion())
                                .numeroRegistro((int) numeroCarrera)
                                .corredor(corredorGrupo.getCorredor())
                                .grupo(grupo)
                                .build();

                        // Guardar el nuevo registro
                        registroCarrera = registroCarreraRepository.save(registroCarrera);
                        // Convertir el RegistroCarrera en RegistroCarreraDto y agregarlo a la lista
                        RegistroCarreraDto registroCarreraDtoCreado = new RegistroCarreraDto(
                                registroCarrera.getId(),
                                CarreraMapper.toCarreraDto(carrera),
                                registroCarrera.getIdentificacion(),
                                registroCarrera.getNumeroRegistro(),
                                registroCarrera.getFechaRegistro(),
                                CorredorMapper.toCorredorDto(registroCarrera.getCorredor()),
                                registroCarrera.getGrupo().getId(),
                                registroCarrera.getEstado(),
                                registroCarrera.getFechaCreacion(),
                                registroCarrera.getFechaModificacion()
                        );
                        registrosCreados.add(registroCarreraDtoCreado);
                    }

                }
                return new RegistroCarreraResponseCreateGrupoDto(registrosCreados);
            }else{
                log.error("El usuario no es el capitan del grupo . " );
                throw new RuntimeException("El usuario no es el capitan del grupo . " );
            }

        }catch (Exception e) {
            log.error("Error guardando el grupo en la carrera . " + e.getMessage());
            throw new RuntimeException("Error guardando el grupo en la carrera. " + e.getMessage());
        }

    }

    @Override
    public RegistroCarreraDto salirCarrera(String idRegistroCarrera){
        UUID registroCarreraUuid = UUID.fromString(idRegistroCarrera);
        RegistroCarrera registroCarrera = registroCarreraRepository.findById(registroCarreraUuid)
                .orElseThrow(() -> new RuntimeException("Registro de carrera no encontrado"));

        // Cambiar el estado del registro a false
        registroCarrera.setEstado(false);

        // Guardar el registro actualizado
        registroCarrera = registroCarreraRepository.save(registroCarrera);

        // Retornar el DTO convertido
        return RegistroCarreraMapper.toRegistroCarreraDto(registroCarrera);
    }
}
