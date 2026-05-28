package com.universidad.coursecatalog.infrastructure.web.controller;

import com.universidad.coursecatalog.application.dto.*;
import com.universidad.coursecatalog.application.usecase.*;
import com.universidad.coursecatalog.infrastructure.web.dto.*;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
@RequiredArgsConstructor
public class CursoController {

    private final CrearCursoUseCase           crearCursoUseCase;
    private final AsignarPrerrequisitosUseCase asignarPrerrequisitosUseCase;
    private final ConsultarVacantesUseCase    consultarVacantesUseCase;

    /**
     * POST /api/cursos
     * Evento: CursoCreado (+ PrerrequisitosAsignados si se pasan prereqs)
     */
    @PostMapping
    public ResponseEntity<CursoResponse> crear(
            @Valid @RequestBody CrearCursoRequest request) {

        CursoResponse response = crearCursoUseCase.execute(new CrearCursoCommand(
            request.getCodigo(),
            request.getNombre(),
            request.getCreditos(),
            request.getCupoMaximo(),
            request.getCodigosPrerrequisitos()
        ));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * POST /api/cursos/{codigo}/prerrequisitos
     * Evento: PrerrequisitosAsignados
     */
    @PostMapping("/{codigo}/prerrequisitos")
    public ResponseEntity<CursoResponse> asignarPrerrequisitos(
            @PathVariable String codigo,
            @Valid @RequestBody AsignarPrerrequisitosRequest request) {

        CursoResponse response = asignarPrerrequisitosUseCase.execute(
            new AsignarPrerrequisitosCommand(codigo, request.getCodigosPrerrequisitos())
        );
        return ResponseEntity.ok(response);
    }

    /**
     * GET /api/cursos/{codigo}/vacantes
     * Evento: VacantesConsultadas
     */
    @GetMapping("/{codigo}/vacantes")
    public ResponseEntity<CursoResponse> consultarVacantes(
            @PathVariable String codigo) {
        return ResponseEntity.ok(consultarVacantesUseCase.execute(codigo));
    }
}
