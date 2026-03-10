package edu.utvt.evaluationsystem.dto.response;

import java.time.LocalDateTime;

public record EstudianteResponse(
        Long id,
        String matricula,
        String nombre,
        String apellido,
        String nombreCompleto,
        String correo,
        Integer semestre,
        String carrera,
        Boolean activo,
        LocalDateTime fechaRegistro
) {}