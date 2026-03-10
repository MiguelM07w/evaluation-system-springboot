package edu.utvt.evaluationsystem.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.util.List;

public record EvaluacionRequest(

        @NotNull(message = "El ID del estudiante es obligatorio")
        Long estudianteId,

        @NotNull(message = "El ID del docente es obligatorio")
        Long docenteId,

        @NotNull(message = "El ID del cuestionario es obligatorio")
        Long cuestionarioId,

        @Size(max = 1000, message = "El comentario no puede exceder 1000 caracteres")
        String comentarioGeneral,

        @Valid
        @NotEmpty(message = "Debe incluir al menos una respuesta")
        List<RespuestaRequest> respuestas
) {}