package edu.utvt.evaluationsystem.mapper;

import edu.utvt.evaluationsystem.data.entities.Pregunta;
import edu.utvt.evaluationsystem.dto.request.PreguntaRequest;
import edu.utvt.evaluationsystem.dto.response.PreguntaResponse;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PreguntaMapper {

    // Request -> Entity
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cuestionario", ignore = true)
    @Mapping(target = "respuestas", ignore = true)
    Pregunta toEntity(PreguntaRequest request);

    // Entity -> Response
    PreguntaResponse toResponse(Pregunta pregunta);

    // List<Entity> -> List<Response>
    List<PreguntaResponse> toResponseList(List<Pregunta> preguntas);

    // List<Request> -> List<Entity>
    List<Pregunta> toEntityList(List<PreguntaRequest> requests);
}