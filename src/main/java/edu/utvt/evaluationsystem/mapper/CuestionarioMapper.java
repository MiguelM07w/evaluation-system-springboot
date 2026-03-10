package edu.utvt.evaluationsystem.mapper;

import edu.utvt.evaluationsystem.data.entities.Cuestionario;
import edu.utvt.evaluationsystem.dto.request.CuestionarioRequest;
import edu.utvt.evaluationsystem.dto.response.CuestionarioResumenResponse;
import edu.utvt.evaluationsystem.dto.response.CuestionarioResponse;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = {PreguntaMapper.class})
public interface CuestionarioMapper {

    // Request -> Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", constant = "true")
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "preguntas", ignore = true)
    @Mapping(target = "evaluaciones", ignore = true)
    Cuestionario toEntity(CuestionarioRequest request);

    // Entity -> Response
    @Mapping(target = "totalPreguntas", expression = "java(cuestionario.getPreguntas() != null ? cuestionario.getPreguntas().size() : 0)")
    CuestionarioResponse toResponse(Cuestionario cuestionario);

    // Entity -> ResumenResponse
    CuestionarioResumenResponse toResumenResponse(Cuestionario cuestionario);

    // List<Entity> -> List<Response>
    List<CuestionarioResponse> toResponseList(List<Cuestionario> cuestionarios);

    // Update Entity from Request
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "activo", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "preguntas", ignore = true)
    @Mapping(target = "evaluaciones", ignore = true)
    void updateEntityFromRequest(CuestionarioRequest request, @MappingTarget Cuestionario cuestionario);
}