package com.inscripciones.demo.usecase;

import com.inscripciones.demo.domain.*;
import com.inscripciones.demo.domain.dto.*;
import com.inscripciones.demo.domain.dto.CorredorGrupo.CreateCorredorGrupoDto;
import com.inscripciones.demo.domain.dto.Grupo.GrupoDto;
import com.inscripciones.demo.domain.dto.SolicitudGrupo.CreateSolicitudGrupoDto;
import com.inscripciones.demo.domain.dto.SolicitudGrupo.SolicitudGrupoDto;
import com.inscripciones.demo.domain.mapper.SolicitudGrupoMapper;
import com.inscripciones.demo.domain.mapper.CorredorMapper;
import com.inscripciones.demo.domain.mapper.GrupoMapper;
import com.inscripciones.demo.repository.*;
import com.inscripciones.demo.usecase.interfaces.ISolicitudGrupoUseCase;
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
public class SolicitudGrupoUseCase implements ISolicitudGrupoUseCase {
    private final SolicitudGrupoRepository solicitudGrupoRepository;
    private final GrupoRepository grupoRepository;
    private final CorredorRepository corredorRepository;
    private final CorredorGrupoRepository corredorGrupoRepository;
    private final EstadoSolicitudRepository estadoSolicitudRepository;
    private final CorredorGrupoUseCase corredorGrupoUseCase;

    @Override
    public Slice<SolicitudGrupoDto> findAll(int page, int size) {
        try {
            Pageable pagination = PageRequest.of(page, size);
            Slice<SolicitudGrupo> grupos = solicitudGrupoRepository.findAll(pagination);
            return SolicitudGrupoMapper.toSolicitudGruposSlice(grupos);
        } catch (Exception e) {
            log.error("Error encontrando todos los SolicitudGrupos. " + e.getMessage());
            throw new RuntimeException("Error encontrando todos los SolicitudGrupos. " + e.getMessage());
        }
    }
    @Override
    public SolicitudGrupoDto afirmarSolicitudGrupo(String solicitudId){
        try {
            UUID idSolicitud = UUID.fromString(solicitudId);
            SolicitudGrupo solicitudGrupo = solicitudGrupoRepository.findById(idSolicitud)
                    .orElseThrow(() -> new RuntimeException("No se encontró la solicitud con id: " + solicitudId ));

            EstadoSolicitud estadoSolicitud = estadoSolicitudRepository.findByTitulo("Afirmativa");

            solicitudGrupo.setEstadoSolicitud(estadoSolicitud);
            solicitudGrupoRepository.save(solicitudGrupo);
            CreateCorredorGrupoDto corredorGrupo = new CreateCorredorGrupoDto(solicitudGrupo.getCorredor().getId(),solicitudGrupo.getGrupo().getId(),false);
            corredorGrupoUseCase.saveCorredorGrupo(corredorGrupo);

            return SolicitudGrupoMapper.toSolicitudGrupoDto(solicitudGrupo);
        }catch (Exception e) {
            log.error("Error afirmando la solicitud. " + e.getMessage());
            throw new RuntimeException("Error afirmando la solicitud. " + e.getMessage());
        }

    }
    @Override
    public SolicitudGrupoDto negarSolicitudGrupo(String solicitudId){
        try {
            UUID idSolicitud = UUID.fromString(solicitudId);
            SolicitudGrupo solicitudGrupo = solicitudGrupoRepository.findById(idSolicitud)
                    .orElseThrow(() -> new RuntimeException("No se encontró la solicitud con id: " + solicitudId ));

            EstadoSolicitud estadoSolicitud = estadoSolicitudRepository.findByTitulo("Negada");

            solicitudGrupo.setEstadoSolicitud(estadoSolicitud);
            solicitudGrupoRepository.save(solicitudGrupo);
            return SolicitudGrupoMapper.toSolicitudGrupoDto(solicitudGrupo);
        }catch (Exception e) {
            log.error("Error afirmando la solicitud. " + e.getMessage());
            throw new RuntimeException("Error afirmando la solicitud. " + e.getMessage());
        }

    }
    @Override
    public SolicitudGrupoDto saveSolicitudGrupo(CreateSolicitudGrupoDto createSolicitudGrupooDto) {
        try {
            System.out.println("idCorrerdor: "+ createSolicitudGrupooDto.corredor().toString());
            // validaciones para las entidades de la solicitud

            Corredor corredor = corredorRepository.findById(createSolicitudGrupooDto.corredor())
                    .orElseThrow(() -> new RuntimeException("No se encontró el corredor con id: " + createSolicitudGrupooDto.corredor()));

            System.out.println("idCorredor: "+ corredor.getId());
            CorredorDto corredorDto = CorredorMapper.toCorredorDto(corredor);

            Grupo grupo = grupoRepository.findById(createSolicitudGrupooDto.grupo())
                    .orElseThrow(() -> new RuntimeException("No se encontró el grupo con id: " + createSolicitudGrupooDto.grupo()));
            GrupoDto grupoDto = GrupoMapper.toGrupoDto(grupo);

            // validaciones para agregar el corredor

            Pageable pageable = PageRequest.of(0, 10);
            Slice<CorredorGrupo> sliceCorredorGrupoDto = corredorGrupoRepository.findByGrupoId(grupo.getId(),pageable);
            if(sliceCorredorGrupoDto.getContent().size() >= grupoDto.cantidadCorredor()) {
                throw new RuntimeException("El grupo ya tiene la cantidad máxima de corredores");
            }
            SolicitudGrupo solicitudGrupo = SolicitudGrupoMapper.createSolicitudGrupoDtoToSolicitudGrupo(createSolicitudGrupooDto,corredorDto,grupoDto);
            System.out.println(solicitudGrupo);
            if (solicitudGrupo.getEstadoSolicitud() == null) {
                EstadoSolicitud pendiente = estadoSolicitudRepository.findByTitulo("Pendiente");
                solicitudGrupo.setEstadoSolicitud(pendiente);

            }
            boolean existeSolicitud = solicitudGrupoRepository.existsByCorredorAndGrupo(corredor,grupo);
            if(existeSolicitud){
                throw new RuntimeException("Ya existe esta solicitud");

            }
            solicitudGrupo.setCorredor(corredor);
            // guardado
            SolicitudGrupo solicitudGrupo1 =  solicitudGrupoRepository.save(solicitudGrupo);
            solicitudGrupo1.setCorredor(corredor);
            return SolicitudGrupoMapper.toSolicitudGrupoDto(solicitudGrupo1);

        }catch (Exception e) {
            log.error("Error Guardando la Solicitud. " + e.getMessage());
            throw new RuntimeException("Error Guardando la Solicitud. " + e.getMessage());
        }

    }

    @Override
    public Slice<SolicitudGrupoDto> findByCorredorPendientes(String corredorId,int page, int size){
        try {
            // validaciones para las entidades de la solicitud
            UUID idCorredor = UUID.fromString(corredorId);
            Pageable pageable = PageRequest.of(page,size);
            Corredor corredor = corredorRepository.findById(idCorredor)
                    .orElseThrow(() -> new RuntimeException("No se encontró el corredor con id: " + corredorId));
            EstadoSolicitud estadoSolicitud = estadoSolicitudRepository.findByTitulo("Pendiente");
            Slice<SolicitudGrupo> solicitudGrupos = solicitudGrupoRepository.findByCorredorAndEstadoSolicitud(corredor,estadoSolicitud,pageable);
            return  SolicitudGrupoMapper.toSolicitudGruposSlice(solicitudGrupos);
        }catch (Exception e) {
            log.error("Error encontrando todos los SolicitudPendientes. " + e.getMessage());
            throw new RuntimeException("Error encontrando todos los SolicitudPendientes. " + e.getMessage());
        }

    }
    @Override
    public Slice<SolicitudGrupoDto> findByGrupoPendientes(String grupoId,int page, int size){
        try {
            // validaciones para las entidades de la solicitud
            UUID idGrupo = UUID.fromString(grupoId);
            Pageable pageable = PageRequest.of(page,size);
            Grupo grupo = grupoRepository.findById(idGrupo)
                    .orElseThrow(() -> new RuntimeException("No se encontró el grupo con id: " + grupoId));
            EstadoSolicitud estadoSolicitud = estadoSolicitudRepository.findByTitulo("Pendiente");
            Slice<SolicitudGrupo> solicitudGrupos = solicitudGrupoRepository.findByGrupoAndEstadoSolicitud(grupo,estadoSolicitud,pageable);
            return  SolicitudGrupoMapper.toSolicitudGruposSlice(solicitudGrupos);
        }catch (Exception e) {
            log.error("Error encontrando todos los SolicitudPendientes. " + e.getMessage());
            throw new RuntimeException("Error encontrando todos los SolicitudPendientes. " + e.getMessage());
        }

    }
    @Override
    public Slice<SolicitudGrupoDto> findByCorredor(String corredorId){
        try {
            // validaciones para las entidades de la solicitud
            UUID idCorredor = UUID.fromString(corredorId);
            Pageable pageable = Pageable.unpaged();
            Corredor corredor = corredorRepository.findById(idCorredor)
                    .orElseThrow(() -> new RuntimeException("No se encontró el corredor con id: " + corredorId));
            Slice<SolicitudGrupo> solicitudGrupos = solicitudGrupoRepository.findByCorredor(corredor,pageable);
            return  SolicitudGrupoMapper.toSolicitudGruposSlice(solicitudGrupos);
        }catch (Exception e) {
            log.error("Error encontrando todos los SolicitudPendientes. " + e.getMessage());
            throw new RuntimeException("Error encontrando todos los SolicitudPendientes. " + e.getMessage());
        }

    }

}
