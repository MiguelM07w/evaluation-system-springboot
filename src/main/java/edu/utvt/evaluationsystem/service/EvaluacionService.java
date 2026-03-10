package edu.utvt.evaluationsystem.service;

import edu.utvt.evaluationsystem.data.entities.*;
import edu.utvt.evaluationsystem.data.repositories.*;
import edu.utvt.evaluationsystem.dto.request.EvaluacionRequest;
import edu.utvt.evaluationsystem.dto.request.RespuestaRequest;
import edu.utvt.evaluationsystem.dto.response.EvaluacionResponse;
import edu.utvt.evaluationsystem.mapper.EvaluacionMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class EvaluacionService {

    private final EvaluacionRepository evaluacionRepository;
    private final EstudianteRepository estudianteRepository;
    private final DocenteRepository docenteRepository;
    private final CuestionarioRepository cuestionarioRepository;
    private final PreguntaRepository preguntaRepository;
    private final EvaluacionMapper evaluacionMapper;

    // ==================== CREAR ====================

    @Transactional
    public EvaluacionResponse crear(EvaluacionRequest request) {
        log.info("Creando evaluacion - Estudiante: {}, Docente: {}, Cuestionario: {}",
                request.estudianteId(), request.docenteId(), request.cuestionarioId());

        // Validar que no exista ya esta evaluacion
        if (evaluacionRepository.existsByEstudianteIdAndDocenteIdAndCuestionarioId(
                request.estudianteId(), request.docenteId(), request.cuestionarioId())) {
            throw new RuntimeException("El estudiante ya evaluo a este docente con este cuestionario");
        }

        // Obtener entidades
        Estudiante estudiante = estudianteRepository.findById(request.estudianteId())
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + request.estudianteId()));

        Docente docente = docenteRepository.findById(request.docenteId())
                .orElseThrow(() -> new RuntimeException("Docente no encontrado con ID: " + request.docenteId()));

        Cuestionario cuestionario = cuestionarioRepository.findById(request.cuestionarioId())
                .orElseThrow(() -> new RuntimeException("Cuestionario no encontrado con ID: " + request.cuestionarioId()));

        // Validar que el cuestionario este activo
        if (!cuestionario.getActivo()) {
            throw new RuntimeException("El cuestionario no esta activo");
        }

        // Validar que se respondieron todas las preguntas
        if (request.respuestas().size() != cuestionario.getPreguntas().size()) {
            throw new RuntimeException("Debe responder todas las preguntas del cuestionario. " +
                    "Esperadas: " + cuestionario.getPreguntas().size() + ", Recibidas: " + request.respuestas().size());
        }

        // Crear mapa de preguntas para validacion
        Map<Long, Pregunta> preguntasMap = cuestionario.getPreguntas().stream()
                .collect(Collectors.toMap(Pregunta::getId, p -> p));

        // Crear evaluacion
        Evaluacion evaluacion = new Evaluacion();
        evaluacion.setEstudiante(estudiante);
        evaluacion.setDocente(docente);
        evaluacion.setCuestionario(cuestionario);
        evaluacion.setComentarioGeneral(request.comentarioGeneral());
        evaluacion.setRespuestas(new ArrayList<>());

        // Crear respuestas
        for (RespuestaRequest respuestaRequest : request.respuestas()) {
            Pregunta pregunta = preguntasMap.get(respuestaRequest.preguntaId());

            if (pregunta == null) {
                throw new RuntimeException("Pregunta no encontrada con ID: " + respuestaRequest.preguntaId());
            }

            Respuesta respuesta = new Respuesta();
            respuesta.setPregunta(pregunta);
            respuesta.setCalificacion(respuestaRequest.calificacion());
            respuesta.setEvaluacion(evaluacion);

            evaluacion.getRespuestas().add(respuesta);
        }

        // Calcular puntaje final
        evaluacion.calcularPuntajeFinal();

        evaluacion = evaluacionRepository.save(evaluacion);

        log.info("Evaluacion creada con ID: {} - Puntaje: {}", evaluacion.getId(), evaluacion.getPuntajeFinal());
        return evaluacionMapper.toResponse(evaluacion);
    }

    // ==================== LEER ====================

    @Transactional(readOnly = true)
    public List<EvaluacionResponse> obtenerTodas() {
        log.info("Obteniendo todas las evaluaciones");
        List<Evaluacion> evaluaciones = evaluacionRepository.findAll();
        return evaluacionMapper.toResponseList(evaluaciones);
    }

    @Transactional(readOnly = true)
    public EvaluacionResponse obtenerPorId(Long id) {
        log.info("Obteniendo evaluacion con ID: {}", id);
        Evaluacion evaluacion = evaluacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Evaluacion no encontrada con ID: " + id));
        return evaluacionMapper.toResponse(evaluacion);
    }

    @Transactional(readOnly = true)
    public List<EvaluacionResponse> obtenerPorEstudiante(Long estudianteId) {
        log.info("Obteniendo evaluaciones del estudiante con ID: {}", estudianteId);
        List<Evaluacion> evaluaciones = evaluacionRepository.findByEstudianteId(estudianteId);
        return evaluacionMapper.toResponseList(evaluaciones);
    }

    @Transactional(readOnly = true)
    public List<EvaluacionResponse> obtenerPorDocente(Long docenteId) {
        log.info("Obteniendo evaluaciones del docente con ID: {}", docenteId);
        List<Evaluacion> evaluaciones = evaluacionRepository.findByDocenteId(docenteId);
        return evaluacionMapper.toResponseList(evaluaciones);
    }

    @Transactional(readOnly = true)
    public BigDecimal obtenerPromedioDocente(Long docenteId) {
        log.info("Calculando promedio del docente con ID: {}", docenteId);

        List<Evaluacion> evaluaciones = evaluacionRepository.findByDocenteId(docenteId);

        if (evaluaciones.isEmpty()) {
            return BigDecimal.ZERO;
        }

        double promedio = evaluaciones.stream()
                .mapToDouble(e -> e.getPuntajeFinal().doubleValue())
                .average()
                .orElse(0.0);

        return BigDecimal.valueOf(promedio).setScale(2, java.math.RoundingMode.HALF_UP);
    }

    // ==================== ELIMINAR ====================

    @Transactional
    public void eliminar(Long id) {
        log.info("Eliminando evaluacion con ID: {}", id);

        if (!evaluacionRepository.existsById(id)) {
            throw new RuntimeException("Evaluacion no encontrada con ID: " + id);
        }

        evaluacionRepository.deleteById(id);
        log.info("Evaluacion eliminada con ID: {}", id);
    }
}