package com.universidad.coursecatalog.infrastructure.web.dto;

import jakarta.validation.constraints.NotEmpty;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.util.List;

@Getter
@NoArgsConstructor
public class AsignarPrerrequisitosRequest {
    @NotEmpty(message = "Debe especificar al menos un prerrequisito")
    private List<String> codigosPrerrequisitos;
}
