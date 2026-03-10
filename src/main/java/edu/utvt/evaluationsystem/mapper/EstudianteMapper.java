package edu.utvt.evaluationsystem.mapper;

import edu.utvt.evaluationsystem.data.entities.Estudiante;
import edu.utvt.evaluationsystem.dto.request.EstudianteRequest;
import edu.utvt.evaluationsystem.dto.response.EstudianteResponse;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface EstudianteMapper {

    // Request -> Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", constant = "true")
    @Mapping(target = "fechaRegistro", ignore = true)
    @Mapping(target = "evaluaciones", ignore = true)
    Estudiante toEntity(EstudianteRequest request);

    // Entity -> Response
    @Mapping(target = "nombreCompleto", expression = "java(estudiante.getNombre() + \" \" + estudiante.getApellido())")
    EstudianteResponse toResponse(Estudiante estudiante);

    // List<Entity> -> List<Response>
    List<EstudianteResponse> toResponseList(List<Estudiante> estudiantes);

    // Update Entity from Request
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", ignore = true)
    @Mapping(target = "fechaRegistro", ignore = true)
    @Mapping(target = "evaluaciones", ignore = true)
    void updateEntityFromRequest(EstudianteRequest request, @MappingTarget Estudiante estudiante);
}