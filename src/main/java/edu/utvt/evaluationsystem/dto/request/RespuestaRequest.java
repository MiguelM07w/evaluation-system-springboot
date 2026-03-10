package edu.utvt.evaluationsystem.dto.request;

import jakarta.validation.constraints.*;

public record RespuestaRequest(

        @NotNull(message = "El ID de la pregunta es obligatorio")
        Long preguntaId,

        @NotNull(message = "La calificacion es obligatoria")
        @Min(value = 1, message = "La calificacion minima es 1")
        @Max(value = 5, message = "La calificacion maxima es 5")
        Integer calificacion
) {}