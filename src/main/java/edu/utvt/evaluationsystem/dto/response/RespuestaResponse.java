package edu.utvt.evaluationsystem.dto.response;

public record RespuestaResponse(
        Long id,
        String textoPregunta,
        Integer ordenPregunta,
        Integer calificacion
) {}