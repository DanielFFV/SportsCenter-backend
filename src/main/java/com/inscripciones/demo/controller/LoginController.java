package com.inscripciones.demo.controller;

import com.inscripciones.demo.domain.dto.Login.LoginRequestDTO;
import com.inscripciones.demo.domain.dto.Login.LoginResponseDTO;
import com.inscripciones.demo.usecase.LoginUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController
@RequestMapping("/login")
public class LoginController {
    private final LoginUseCase loginUseCase;

    @PostMapping
    public ResponseEntity<LoginResponseDTO> login(@Valid  @RequestBody LoginRequestDTO loginRequestDTO) {
        LoginResponseDTO response = loginUseCase.login(loginRequestDTO);
        return ResponseEntity.ok(response);
    }
}
