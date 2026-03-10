package edu.utvt.evaluationsystem.controller;

import edu.utvt.evaluationsystem.dto.request.EvaluacionRequest;
import edu.utvt.evaluationsystem.dto.response.EvaluacionResponse;
import edu.utvt.evaluationsystem.service.EvaluacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/evaluaciones")
@RequiredArgsConstructor
@Tag(name = "Evaluaciones", description = "API para gestionar evaluaciones de docentes")
public class EvaluacionController {

    private final EvaluacionService evaluacionService;

    @PostMapping
    @Operation(summary = "Crear evaluacion", description = "Crea una nueva evaluacion de un docente por un estudiante")
    public ResponseEntity<EvaluacionResponse> crear(@Valid @RequestBody EvaluacionRequest request) {
        EvaluacionResponse response = evaluacionService.crear(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Obtener todas", description = "Obtiene la lista de todas las evaluaciones")
    public ResponseEntity<List<EvaluacionResponse>> obtenerTodas() {
        List<EvaluacionResponse> response = evaluacionService.obtenerTodas();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener por ID", description = "Obtiene una evaluacion por su ID")
    public ResponseEntity<EvaluacionResponse> obtenerPorId(@PathVariable Long id) {
        EvaluacionResponse response = evaluacionService.obtenerPorId(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/estudiante/{estudianteId}")
    @Operation(summary = "Obtener por estudiante", description = "Obtiene todas las evaluaciones realizadas por un estudiante")
    public ResponseEntity<List<EvaluacionResponse>> obtenerPorEstudiante(@PathVariable Long estudianteId) {
        List<EvaluacionResponse> response = evaluacionService.obtenerPorEstudiante(estudianteId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/docente/{docenteId}")
    @Operation(summary = "Obtener por docente", description = "Obtiene todas las evaluaciones recibidas por un docente")
    public ResponseEntity<List<EvaluacionResponse>> obtenerPorDocente(@PathVariable Long docenteId) {
        List<EvaluacionResponse> response = evaluacionService.obtenerPorDocente(docenteId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/docente/{docenteId}/promedio")
    @Operation(summary = "Obtener promedio de docente", description = "Calcula el puntaje promedio de un docente")
    public ResponseEntity<BigDecimal> obtenerPromedioDocente(@PathVariable Long docenteId) {
        BigDecimal promedio = evaluacionService.obtenerPromedioDocente(docenteId);
        return ResponseEntity.ok(promedio);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar evaluacion", description = "Elimina una evaluacion del sistema")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        evaluacionService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}