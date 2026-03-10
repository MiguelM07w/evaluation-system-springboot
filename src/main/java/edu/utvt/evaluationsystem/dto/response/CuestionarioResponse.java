package edu.utvt.evaluationsystem.dto.response;

import java.time.LocalDateTime;
import java.util.List;

public record CuestionarioResponse(
        Long id,
        String titulo,
        String descripcion,
        String periodoAcademico,
        Boolean activo,
        LocalDateTime fechaCreacion,
        Integer totalPreguntas,
        List<PreguntaResponse> preguntas
) {}