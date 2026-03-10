package edu.utvt.evaluationsystem.service;

import edu.utvt.evaluationsystem.data.entities.Docente;
import edu.utvt.evaluationsystem.data.repositories.DocenteRepository;
import edu.utvt.evaluationsystem.dto.request.DocenteRequest;
import edu.utvt.evaluationsystem.dto.response.DocenteResponse;
import edu.utvt.evaluationsystem.mapper.DocenteMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class DocenteService {

    private final DocenteRepository docenteRepository;
    private final DocenteMapper docenteMapper;

    // ==================== CREAR ====================

    @Transactional
    public DocenteResponse crear(DocenteRequest request) {
        log.info("Creando docente con numero de empleado: {}", request.numeroEmpleado());

        // Validar que no exista el numero de empleado
        if (docenteRepository.existsByNumeroEmpleado(request.numeroEmpleado())) {
            throw new RuntimeException("Ya existe un docente con el numero de empleado: " + request.numeroEmpleado());
        }

        // Validar que no exista el correo
        if (docenteRepository.existsByCorreo(request.correo())) {
            throw new RuntimeException("Ya existe un docente con el correo: " + request.correo());
        }

        Docente docente = docenteMapper.toEntity(request);
        docente = docenteRepository.save(docente);

        log.info("Docente creado con ID: {}", docente.getId());
        return docenteMapper.toResponse(docente);
    }

    // ==================== LEER ====================

    @Transactional(readOnly = true)
    public List<DocenteResponse> obtenerTodos() {
        log.info("Obteniendo todos los docentes");
        List<Docente> docentes = docenteRepository.findAll();
        return docenteMapper.toResponseList(docentes);
    }

    @Transactional(readOnly = true)
    public DocenteResponse obtenerPorId(Long id) {
        log.info("Obteniendo docente con ID: {}", id);
        Docente docente = docenteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Docente no encontrado con ID: " + id));
        return docenteMapper.toResponse(docente);
    }

    @Transactional(readOnly = true)
    public DocenteResponse obtenerPorNumeroEmpleado(String numeroEmpleado) {
        log.info("Obteniendo docente con numero de empleado: {}", numeroEmpleado);
        Docente docente = docenteRepository.findByNumeroEmpleado(numeroEmpleado)
                .orElseThrow(() -> new RuntimeException("Docente no encontrado con numero de empleado: " + numeroEmpleado));
        return docenteMapper.toResponse(docente);
    }

    // ==================== ACTUALIZAR ====================

    @Transactional
    public DocenteResponse actualizar(Long id, DocenteRequest request) {
        log.info("Actualizando docente con ID: {}", id);

        Docente docente = docenteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Docente no encontrado con ID: " + id));

        // Validar numero de empleado si cambio
        if (!docente.getNumeroEmpleado().equals(request.numeroEmpleado()) &&
                docenteRepository.existsByNumeroEmpleado(request.numeroEmpleado())) {
            throw new RuntimeException("Ya existe un docente con el numero de empleado: " + request.numeroEmpleado());
        }

        // Validar correo si cambio
        if (!docente.getCorreo().equals(request.correo()) &&
                docenteRepository.existsByCorreo(request.correo())) {
            throw new RuntimeException("Ya existe un docente con el correo: " + request.correo());
        }

        docenteMapper.updateEntityFromRequest(request, docente);
        docente = docenteRepository.save(docente);

        log.info("Docente actualizado con ID: {}", docente.getId());
        return docenteMapper.toResponse(docente);
    }

    // ==================== ELIMINAR ====================

    @Transactional
    public void eliminar(Long id) {
        log.info("Eliminando docente con ID: {}", id);

        if (!docenteRepository.existsById(id)) {
            throw new RuntimeException("Docente no encontrado con ID: " + id);
        }

        docenteRepository.deleteById(id);
        log.info("Docente eliminado con ID: {}", id);
    }

    // ==================== ACTIVAR/DESACTIVAR ====================

    @Transactional
    public DocenteResponse cambiarEstado(Long id, Boolean activo) {
        log.info("Cambiando estado de docente con ID: {} a activo: {}", id, activo);

        Docente docente = docenteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Docente no encontrado con ID: " + id));

        docente.setActivo(activo);
        docente = docenteRepository.save(docente);

        return docenteMapper.toResponse(docente);
    }
}