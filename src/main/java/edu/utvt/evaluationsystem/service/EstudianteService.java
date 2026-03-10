package edu.utvt.evaluationsystem.service;

import edu.utvt.evaluationsystem.data.entities.Estudiante;
import edu.utvt.evaluationsystem.data.repositories.EstudianteRepository;
import edu.utvt.evaluationsystem.dto.request.EstudianteRequest;
import edu.utvt.evaluationsystem.dto.response.EstudianteResponse;
import edu.utvt.evaluationsystem.mapper.EstudianteMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;
    private final EstudianteMapper estudianteMapper;

    // ==================== CREAR ====================

    @Transactional
    public EstudianteResponse crear(EstudianteRequest request) {
        log.info("Creando estudiante con matricula: {}", request.matricula());

        // Validar que no exista la matricula
        if (estudianteRepository.existsByMatricula(request.matricula())) {
            throw new RuntimeException("Ya existe un estudiante con la matricula: " + request.matricula());
        }

        // Validar que no exista el correo
        if (estudianteRepository.existsByCorreo(request.correo())) {
            throw new RuntimeException("Ya existe un estudiante con el correo: " + request.correo());
        }

        Estudiante estudiante = estudianteMapper.toEntity(request);
        estudiante = estudianteRepository.save(estudiante);

        log.info("Estudiante creado con ID: {}", estudiante.getId());
        return estudianteMapper.toResponse(estudiante);
    }

    // ==================== LEER ====================

    @Transactional(readOnly = true)
    public List<EstudianteResponse> obtenerTodos() {
        log.info("Obteniendo todos los estudiantes");
        List<Estudiante> estudiantes = estudianteRepository.findAll();
        return estudianteMapper.toResponseList(estudiantes);
    }

    @Transactional(readOnly = true)
    public EstudianteResponse obtenerPorId(Long id) {
        log.info("Obteniendo estudiante con ID: {}", id);
        Estudiante estudiante = estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + id));
        return estudianteMapper.toResponse(estudiante);
    }

    @Transactional(readOnly = true)
    public EstudianteResponse obtenerPorMatricula(String matricula) {
        log.info("Obteniendo estudiante con matricula: {}", matricula);
        Estudiante estudiante = estudianteRepository.findByMatricula(matricula)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con matricula: " + matricula));
        return estudianteMapper.toResponse(estudiante);
    }

    // ==================== ACTUALIZAR ====================

    @Transactional
    public EstudianteResponse actualizar(Long id, EstudianteRequest request) {
        log.info("Actualizando estudiante con ID: {}", id);

        Estudiante estudiante = estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + id));

        // Validar matricula si cambio
        if (!estudiante.getMatricula().equals(request.matricula()) &&
                estudianteRepository.existsByMatricula(request.matricula())) {
            throw new RuntimeException("Ya existe un estudiante con la matricula: " + request.matricula());
        }

        // Validar correo si cambio
        if (!estudiante.getCorreo().equals(request.correo()) &&
                estudianteRepository.existsByCorreo(request.correo())) {
            throw new RuntimeException("Ya existe un estudiante con el correo: " + request.correo());
        }

        estudianteMapper.updateEntityFromRequest(request, estudiante);
        estudiante = estudianteRepository.save(estudiante);

        log.info("Estudiante actualizado con ID: {}", estudiante.getId());
        return estudianteMapper.toResponse(estudiante);
    }

    // ==================== ELIMINAR ====================

    @Transactional
    public void eliminar(Long id) {
        log.info("Eliminando estudiante con ID: {}", id);

        if (!estudianteRepository.existsById(id)) {
            throw new RuntimeException("Estudiante no encontrado con ID: " + id);
        }

        estudianteRepository.deleteById(id);
        log.info("Estudiante eliminado con ID: {}", id);
    }

    // ==================== ACTIVAR/DESACTIVAR ====================

    @Transactional
    public EstudianteResponse cambiarEstado(Long id, Boolean activo) {
        log.info("Cambiando estado de estudiante con ID: {} a activo: {}", id, activo);

        Estudiante estudiante = estudianteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con ID: " + id));

        estudiante.setActivo(activo);
        estudiante = estudianteRepository.save(estudiante);

        return estudianteMapper.toResponse(estudiante);
    }
}