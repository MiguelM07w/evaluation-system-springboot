package edu.utvt.evaluationsystem.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;

public record CuestionarioRequest(

        @NotBlank(message = "El titulo es obligatorio")
        @Size(max = 100, message = "El titulo no puede exceder 100 caracteres")
        String titulo,

        @Size(max = 255, message = "La descripcion no puede exceder 255 caracteres")
        String descripcion,

        @NotBlank(message = "El periodo academico es obligatorio")
        @Size(max = 50, message = "El periodo academico no puede exceder 50 caracteres")
        String periodoAcademico,

        @Valid
        @Size(min = 3, message = "El cuestionario debe tener al menos 3 preguntas")
        List<PreguntaRequest> preguntas
) {}