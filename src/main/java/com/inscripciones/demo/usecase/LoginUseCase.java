package com.inscripciones.demo.usecase;

import com.inscripciones.demo.domain.Corredor;
import com.inscripciones.demo.domain.CorredorGrupo;
import com.inscripciones.demo.domain.Grupo;
import com.inscripciones.demo.domain.Persona;
import com.inscripciones.demo.domain.dto.Login.LoginRequestDTO;
import com.inscripciones.demo.domain.dto.Login.LoginResponseDTO;
import com.inscripciones.demo.domain.mapper.CorredorMapper;
import com.inscripciones.demo.domain.mapper.GrupoMapper;
import com.inscripciones.demo.domain.mapper.PersonaMapper;
import com.inscripciones.demo.repository.CorredorGrupoRepository;
import com.inscripciones.demo.repository.CorredorRepository;
import com.inscripciones.demo.repository.PersonaRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
@RequiredArgsConstructor
@Slf4j
@Service
public class LoginUseCase {
    private final PersonaRepository personaRepository;
    private final CorredorRepository corredorRepository;
    private final CorredorGrupoRepository corredorGrupoRepository;

    public LoginResponseDTO login(LoginRequestDTO loginRequestDTO) {
        Persona persona = personaRepository.findByEmail(loginRequestDTO.email())
                .orElseThrow(() -> new RuntimeException("Persona no encontrada con el email: " + loginRequestDTO.email()));


        Corredor corredor = corredorRepository.findByPersonaId(persona.getId());
        System.out.println(corredor.getId());
        System.out.println(persona.getId());
        Grupo grupo = null;
        if (corredor.getId() != null) {
            CorredorGrupo corredorGrupo = corredorGrupoRepository.findByCorredor_Id(corredor.getId());
            if (corredorGrupo != null) {
                grupo = corredorGrupo.getGrupo();
            }
        }

        if (!persona.getEstado()) {
            return null;
        }

        return new LoginResponseDTO(
                PersonaMapper.toPersonaDto(persona),
                CorredorMapper.toCorredorDto(corredor),
                grupo != null ? GrupoMapper.toGrupoDto(grupo) : null
        );
    }
}
