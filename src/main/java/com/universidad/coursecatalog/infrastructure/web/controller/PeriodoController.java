package com.universidad.coursecatalog.infrastructure.web.controller;

import com.universidad.coursecatalog.application.dto.AbrirPeriodoCommand;
import com.universidad.coursecatalog.application.dto.PeriodoResponse;
import com.universidad.coursecatalog.application.usecase.AbrirPeriodoUseCase;
import com.universidad.coursecatalog.infrastructure.web.dto.AbrirPeriodoRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * REST CONTROLLER — Periodos Académicos
 *
 *   POST /api/periodos → InscripcionesAbiertas
 */
@RestController
@RequestMapping("/api/periodos")
@RequiredArgsConstructor
public class PeriodoController {

    private final AbrirPeriodoUseCase abrirPeriodoUseCase;

    /**
     * POST /api/periodos
     * Evento: InscripcionesAbiertas
     */
    @PostMapping
    public ResponseEntity<PeriodoResponse> abrir(
            @Valid @RequestBody AbrirPeriodoRequest request) {

        PeriodoResponse response = abrirPeriodoUseCase.execute(
            new AbrirPeriodoCommand(request.getCodigo(), request.getFechaInicio())
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}
