package edu.utvt.evaluationsystem.mapper;

import edu.utvt.evaluationsystem.data.entities.Respuesta;
import edu.utvt.evaluationsystem.dto.response.RespuestaResponse;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring")
public interface RespuestaMapper {

    // Entity -> Response
    @Mapping(target = "textoPregunta", source = "pregunta.texto")
    @Mapping(target = "ordenPregunta", source = "pregunta.orden")
    RespuestaResponse toResponse(Respuesta respuesta);

    // List<Entity> -> List<Response>
    List<RespuestaResponse> toResponseList(List<Respuesta> respuestas);
}