package edu.utvt.evaluationsystem.controller;

import edu.utvt.evaluationsystem.dto.request.EstudianteRequest;
import edu.utvt.evaluationsystem.dto.response.EstudianteResponse;
import edu.utvt.evaluationsystem.service.EstudianteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/estudiantes")
@RequiredArgsConstructor
@Tag(name = "Estudiantes", description = "API para gestionar estudiantes (evaluadores)")
public class EstudianteController {

    private final EstudianteService estudianteService;

    @PostMapping
    @Operation(summary = "Crear estudiante", description = "Crea un nuevo estudiante en el sistema")
    public ResponseEntity<EstudianteResponse> crear(@Valid @RequestBody EstudianteRequest request) {
        EstudianteResponse response = estudianteService.crear(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Obtener todos", description = "Obtiene la lista de todos los estudiantes")
    public ResponseEntity<List<EstudianteResponse>> obtenerTodos() {
        List<EstudianteResponse> response = estudianteService.obtenerTodos();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener por ID", description = "Obtiene un estudiante por su ID")
    public ResponseEntity<EstudianteResponse> obtenerPorId(@PathVariable Long id) {
        EstudianteResponse response = estudianteService.obtenerPorId(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/matricula/{matricula}")
    @Operation(summary = "Obtener por matricula", description = "Obtiene un estudiante por su matricula")
    public ResponseEntity<EstudianteResponse> obtenerPorMatricula(@PathVariable String matricula) {
        EstudianteResponse response = estudianteService.obtenerPorMatricula(matricula);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar estudiante", description = "Actualiza los datos de un estudiante")
    public ResponseEntity<EstudianteResponse> actualizar(@PathVariable Long id, @Valid @RequestBody EstudianteRequest request) {
        EstudianteResponse response = estudianteService.actualizar(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar estudiante", description = "Elimina un estudiante del sistema")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        estudianteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/estado")
    @Operation(summary = "Cambiar estado", description = "Activa o desactiva un estudiante")
    public ResponseEntity<EstudianteResponse> cambiarEstado(@PathVariable Long id, @RequestParam Boolean activo) {
        EstudianteResponse response = estudianteService.cambiarEstado(id, activo);
        return ResponseEntity.ok(response);
    }
}