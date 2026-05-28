package com.universidad.coursecatalog.infrastructure.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Getter
@NoArgsConstructor
public class AbrirPeriodoRequest {
    @NotBlank(message = "El código del periodo es requerido")
    private String codigo;

    @NotNull(message = "La fecha de inicio es requerida")
    private LocalDate fechaInicio;
}
