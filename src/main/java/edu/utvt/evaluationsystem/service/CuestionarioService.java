package edu.utvt.evaluationsystem.service;

import edu.utvt.evaluationsystem.data.entities.Cuestionario;
import edu.utvt.evaluationsystem.data.entities.Pregunta;
import edu.utvt.evaluationsystem.data.repositories.CuestionarioRepository;
import edu.utvt.evaluationsystem.dto.request.CuestionarioRequest;
import edu.utvt.evaluationsystem.dto.request.PreguntaRequest;
import edu.utvt.evaluationsystem.dto.response.CuestionarioResponse;
import edu.utvt.evaluationsystem.mapper.CuestionarioMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CuestionarioService {

    private final CuestionarioRepository cuestionarioRepository;
    private final CuestionarioMapper cuestionarioMapper;

    // ==================== CREAR ====================

    @Transactional
    public CuestionarioResponse crear(CuestionarioRequest request) {
        log.info("Creando cuestionario: {}", request.titulo());

        // Validar que tenga al menos 3 preguntas
        if (request.preguntas() == null || request.preguntas().size() < 3) {
            throw new RuntimeException("El cuestionario debe tener al menos 3 preguntas");
        }

        Cuestionario cuestionario = cuestionarioMapper.toEntity(request);
        cuestionario.setPreguntas(new ArrayList<>());

        // Agregar preguntas
        for (PreguntaRequest preguntaRequest : request.preguntas()) {
            Pregunta pregunta = new Pregunta();
            pregunta.setTexto(preguntaRequest.texto());
            pregunta.setOrden(preguntaRequest.orden());
            pregunta.setCuestionario(cuestionario);
            cuestionario.getPreguntas().add(pregunta);
        }

        cuestionario = cuestionarioRepository.save(cuestionario);

        log.info("Cuestionario creado con ID: {} y {} preguntas", cuestionario.getId(), cuestionario.getPreguntas().size());
        return cuestionarioMapper.toResponse(cuestionario);
    }

    // ==================== LEER ====================

    @Transactional(readOnly = true)
    public List<CuestionarioResponse> obtenerTodos() {
        log.info("Obteniendo todos los cuestionarios");
        List<Cuestionario> cuestionarios = cuestionarioRepository.findAll();
        return cuestionarioMapper.toResponseList(cuestionarios);
    }

    @Transactional(readOnly = true)
    public List<CuestionarioResponse> obtenerActivos() {
        log.info("Obteniendo cuestionarios activos");
        List<Cuestionario> cuestionarios = cuestionarioRepository.findByActivoTrue();
        return cuestionarioMapper.toResponseList(cuestionarios);
    }

    @Transactional(readOnly = true)
    public CuestionarioResponse obtenerPorId(Long id) {
        log.info("Obteniendo cuestionario con ID: {}", id);
        Cuestionario cuestionario = cuestionarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuestionario no encontrado con ID: " + id));
        return cuestionarioMapper.toResponse(cuestionario);
    }

    // ==================== ACTUALIZAR ====================

    @Transactional
    public CuestionarioResponse actualizar(Long id, CuestionarioRequest request) {
        log.info("Actualizando cuestionario con ID: {}", id);

        Cuestionario cuestionario = cuestionarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuestionario no encontrado con ID: " + id));

        // Actualizar datos basicos
        cuestionarioMapper.updateEntityFromRequest(request, cuestionario);

        // Si vienen preguntas nuevas, actualizar
        if (request.preguntas() != null && !request.preguntas().isEmpty()) {
            // Validar minimo 3 preguntas
            if (request.preguntas().size() < 3) {
                throw new RuntimeException("El cuestionario debe tener al menos 3 preguntas");
            }

            // Limpiar preguntas anteriores y agregar nuevas
            cuestionario.getPreguntas().clear();

            for (PreguntaRequest preguntaRequest : request.preguntas()) {
                Pregunta pregunta = new Pregunta();
                pregunta.setTexto(preguntaRequest.texto());
                pregunta.setOrden(preguntaRequest.orden());
                pregunta.setCuestionario(cuestionario);
                cuestionario.getPreguntas().add(pregunta);
            }
        }

        cuestionario = cuestionarioRepository.save(cuestionario);

        log.info("Cuestionario actualizado con ID: {}", cuestionario.getId());
        return cuestionarioMapper.toResponse(cuestionario);
    }

    // ==================== ELIMINAR ====================

    @Transactional
    public void eliminar(Long id) {
        log.info("Eliminando cuestionario con ID: {}", id);

        if (!cuestionarioRepository.existsById(id)) {
            throw new RuntimeException("Cuestionario no encontrado con ID: " + id);
        }

        cuestionarioRepository.deleteById(id);
        log.info("Cuestionario eliminado con ID: {}", id);
    }

    // ==================== ACTIVAR/DESACTIVAR ====================

    @Transactional
    public CuestionarioResponse cambiarEstado(Long id, Boolean activo) {
        log.info("Cambiando estado de cuestionario con ID: {} a activo: {}", id, activo);

        Cuestionario cuestionario = cuestionarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cuestionario no encontrado con ID: " + id));

        cuestionario.setActivo(activo);
        cuestionario = cuestionarioRepository.save(cuestionario);

        return cuestionarioMapper.toResponse(cuestionario);
    }
}