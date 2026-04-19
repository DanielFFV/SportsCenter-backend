package com.inscripciones.demo.domain.dto.Login;

import com.inscripciones.demo.domain.dto.CorredorDto;
import com.inscripciones.demo.domain.dto.Grupo.GrupoDto;
import com.inscripciones.demo.domain.dto.Persona.PersonaDto;

public record LoginResponseDTO(
        PersonaDto persona,
        CorredorDto corredor,
        GrupoDto grupo

)
{

}
