package edu.utvt.evaluationsystem.dto.request;

import jakarta.validation.constraints.*;

public record EstudianteRequest(

        @NotBlank(message = "La matricula es obligatoria")
        @Size(max = 20, message = "La matricula no puede exceder 20 caracteres")
        String matricula,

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

        @NotNull(message = "El semestre es obligatorio")
        @Min(value = 1, message = "El semestre minimo es 1")
        @Max(value = 12, message = "El semestre maximo es 12")
        Integer semestre,

        @NotBlank(message = "La carrera es obligatoria")
        @Size(max = 100, message = "La carrera no puede exceder 100 caracteres")
        String carrera
) {}