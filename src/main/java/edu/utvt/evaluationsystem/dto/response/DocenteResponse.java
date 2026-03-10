package edu.utvt.evaluationsystem.dto.response;

import java.time.LocalDate;

public record DocenteResponse(
        Long id,
        String numeroEmpleado,
        String nombre,
        String apellido,
        String nombreCompleto,
        String correo,
        String departamento,
        String especialidad,
        Boolean activo,
        LocalDate fechaContratacion
) {}