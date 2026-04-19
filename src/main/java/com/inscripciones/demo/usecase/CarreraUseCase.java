package com.inscripciones.demo.usecase;

import com.inscripciones.demo.domain.Carrera;
import com.inscripciones.demo.domain.dto.Carrera.CarreraDto;
import com.inscripciones.demo.domain.dto.Carrera.CreateCarreraDto;
import com.inscripciones.demo.domain.mapper.CarreraMapper;
import com.inscripciones.demo.repository.CarreraRepository;
import com.inscripciones.demo.repository.RegistroCarreraRepository;
import com.inscripciones.demo.usecase.interfaces.ICarreraUseCase;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

@RequiredArgsConstructor
@Slf4j
@Service
public class CarreraUseCase implements ICarreraUseCase {
    private final CarreraRepository carreraRepository;
    private final RegistroCarreraRepository registroCarreraRepository;
    @Override
    public Slice<CarreraDto> findAll(int page, int size) {
        try {
            Pageable pagination = PageRequest.of(page, size);
            Slice<Carrera> carreras = carreraRepository.findAll(pagination);
            return CarreraMapper.toCarrerasSlice(carreras);
        } catch (Exception e) {
            log.error("Error encontrando todas las Carreras. " + e.getMessage());
            throw new RuntimeException("Error encontrando todas las Carreras. " + e.getMessage());
        }
    }

    @Override
    public CarreraDto findById(UUID id) {
        Optional<Carrera> carrera = carreraRepository.findById(id);
        if (carrera.isEmpty()) {
            throw new RuntimeException("No se ha encontrado la carrera");
        }
        return CarreraMapper.toCarreraDto(carrera.get());
    }

    @Override
    public CarreraDto saveCarrera(CreateCarreraDto createCarreraDto) {
        boolean existCarrera = carreraRepository.existsByNombreCarreraAndFechaCarrera(
                createCarreraDto.nombreCarrera(), createCarreraDto.fechaCarrera()
        );

        if (existCarrera) {
            throw new RuntimeException("Ya se encuentra registrada una carrera con nombre: " + createCarreraDto.nombreCarrera() +
                    " en la fecha: " + createCarreraDto.fechaCarrera());
        }

        Carrera carrera = CarreraMapper.createCarreraDtoToCarrera(createCarreraDto);
        carrera = carreraRepository.save(carrera);

        return CarreraMapper.toCarreraDto(carrera);
    }
    @Override
    public Slice<CarreraDto> carrerasVigentes(int page,int size){
        try {
            Pageable pagination = PageRequest.of(page,size);
            Date hoy = new Date();
            Slice<Carrera> carreras = carreraRepository.findByFechaCarreraAfterAndEstado(hoy,true,pagination);

            return CarreraMapper.toCarrerasSlice(carreras);
        }catch (Exception e){
            log.error("Error encontrando todas las carreras: " +e.getMessage());
            throw new RuntimeException("Error encontrando todas las carreras: "+e.getMessage());
        }
    }

}
