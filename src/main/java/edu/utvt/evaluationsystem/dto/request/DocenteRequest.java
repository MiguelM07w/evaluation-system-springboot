package edu.utvt.evaluationsystem.dto.request;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public record DocenteRequest(

        @NotBlank(message = "El numero de empleado es obligatorio")
        @Size(max = 20, message = "El numero de empleado no puede exceder 20 caracteres")
        String numeroEmpleado,

        @NotBlank(message = "El nombre es obligatorio")
        @Size(max = 50, message = "El nombre no puede exceder 50 caracteres")
        String nombre,

        @NotBlank(message = "El apellido es obligatorio")
        @Size(max = 50, message = "El apellido no puede exceder 50 caracteres")
        String apellido,

        @NotBlank(message = "El correo es obligatorio")
        @Email(message = "El correo debe tener un formato valido")
        @Size(max = 100, message = "El correo no puede exceder 100 caracteres")
        String correo,

        @NotBlank(message = "El departamento es obligatorio")
        @Size(max = 100, message = "El departamento no puede exceder 100 caracteres")
        String departamento,

        @Size(max = 150, message = "La especialidad no puede exceder 150 caracteres")
        String especialidad,

        LocalDate fechaContratacion
) {}