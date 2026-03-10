package edu.utvt.evaluationsystem.dto.response;

public record PreguntaResponse(
        Long id,
        String texto,
        Integer orden
) {}