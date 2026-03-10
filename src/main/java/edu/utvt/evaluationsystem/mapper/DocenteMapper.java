package edu.utvt.evaluationsystem.mapper;

import edu.utvt.evaluationsystem.data.entities.Docente;
import edu.utvt.evaluationsystem.dto.request.DocenteRequest;
import edu.utvt.evaluationsystem.dto.response.DocenteResponse;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface DocenteMapper {

    // Request -> Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", constant = "true")
    @Mapping(target = "evaluaciones", ignore = true)
    Docente toEntity(DocenteRequest request);

    // Entity -> Response
    @Mapping(target = "nombreCompleto", expression = "java(docente.getNombre() + \" \" + docente.getApellido())")
    DocenteResponse toResponse(Docente docente);

    // List<Entity> -> List<Response>
    List<DocenteResponse> toResponseList(List<Docente> docentes);

    // Update Entity from Request
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", ignore = true)
    @Mapping(target = "evaluaciones", ignore = true)
    void updateEntityFromRequest(DocenteRequest request, @MappingTarget Docente docente);
}