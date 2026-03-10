package edu.utvt.evaluationsystem.mapper;

import edu.utvt.evaluationsystem.data.entities.Evaluacion;
import edu.utvt.evaluationsystem.dto.response.EvaluacionResponse;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = {EstudianteMapper.class, DocenteMapper.class, CuestionarioMapper.class, RespuestaMapper.class})
public interface EvaluacionMapper {

    // Entity -> Response
    @Mapping(target = "cuestionario", source = "cuestionario", qualifiedByName = "toResumen")
    EvaluacionResponse toResponse(Evaluacion evaluacion);

    // List<Entity> -> List<Response>
    List<EvaluacionResponse> toResponseList(List<Evaluacion> evaluaciones);

    // Metodo auxiliar para mapear cuestionario a resumen
    @Named("toResumen")
    default edu.utvt.evaluationsystem.dto.response.CuestionarioResumenResponse mapCuestionarioToResumen(
            edu.utvt.evaluationsystem.data.entities.Cuestionario cuestionario) {
        if (cuestionario == null) {
            return null;
        }
        return new edu.utvt.evaluationsystem.dto.response.CuestionarioResumenResponse(
                cuestionario.getId(),
                cuestionario.getTitulo(),
                cuestionario.getPeriodoAcademico()
        );
    }
}