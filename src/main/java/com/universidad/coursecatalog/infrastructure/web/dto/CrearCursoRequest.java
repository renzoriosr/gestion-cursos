package com.universidad.coursecatalog.infrastructure.web.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.util.List;

/** DTO de entrada REST para crear un curso */
@Getter
@NoArgsConstructor
public class CrearCursoRequest {

    @NotBlank(message = "El código del curso es requerido")
    @Size(min = 3, max = 15, message = "El código debe tener entre 3 y 15 caracteres")
    private String codigo;

    @NotBlank(message = "El nombre del curso es requerido")
    private String nombre;

    @Min(value = 1, message = "Los créditos deben ser al menos 1")
    private int creditos;

    @Min(value = 1, message = "El cupo máximo debe ser al menos 1")
    private int cupoMaximo;

    private List<String> codigosPrerrequisitos;
}
