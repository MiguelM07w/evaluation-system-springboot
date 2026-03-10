package edu.utvt.evaluationsystem.dto.request;

import jakarta.validation.constraints.*;

public record PreguntaRequest(

        @NotBlank(message = "El texto de la pregunta es obligatorio")
        @Size(max = 255, message = "El texto no puede exceder 255 caracteres")
        String texto,

        @NotNull(message = "El orden es obligatorio")
        @Min(value = 1, message = "El orden minimo es 1")
        Integer orden
) {}