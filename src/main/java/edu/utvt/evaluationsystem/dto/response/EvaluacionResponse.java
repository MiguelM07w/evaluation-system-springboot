package edu.utvt.evaluationsystem.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record EvaluacionResponse(
        Long id,
        BigDecimal puntajeFinal,
        String comentarioGeneral,
        LocalDateTime fechaEvaluacion,
        EstudianteResponse estudiante,
        DocenteResponse docente,
        CuestionarioResumenResponse cuestionario,
        List<RespuestaResponse> respuestas
) {}