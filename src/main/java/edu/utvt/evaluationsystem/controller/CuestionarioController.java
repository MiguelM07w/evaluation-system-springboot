package edu.utvt.evaluationsystem.controller;

import edu.utvt.evaluationsystem.dto.request.CuestionarioRequest;
import edu.utvt.evaluationsystem.dto.response.CuestionarioResponse;
import edu.utvt.evaluationsystem.service.CuestionarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cuestionarios")
@RequiredArgsConstructor
@Tag(name = "Cuestionarios", description = "API para gestionar cuestionarios de evaluacion")
public class CuestionarioController {

    private final CuestionarioService cuestionarioService;

    @PostMapping
    @Operation(summary = "Crear cuestionario", description = "Crea un nuevo cuestionario con sus preguntas (minimo 3)")
    public ResponseEntity<CuestionarioResponse> crear(@Valid @RequestBody CuestionarioRequest request) {
        CuestionarioResponse response = cuestionarioService.crear(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Obtener todos", description = "Obtiene la lista de todos los cuestionarios")
    public ResponseEntity<List<CuestionarioResponse>> obtenerTodos() {
        List<CuestionarioResponse> response = cuestionarioService.obtenerTodos();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/activos")
    @Operation(summary = "Obtener activos", description = "Obtiene solo los cuestionarios activos")
    public ResponseEntity<List<CuestionarioResponse>> obtenerActivos() {
        List<CuestionarioResponse> response = cuestionarioService.obtenerActivos();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener por ID", description = "Obtiene un cuestionario por su ID")
    public ResponseEntity<CuestionarioResponse> obtenerPorId(@PathVariable Long id) {
        CuestionarioResponse response = cuestionarioService.obtenerPorId(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar cuestionario", description = "Actualiza los datos de un cuestionario y sus preguntas")
    public ResponseEntity<CuestionarioResponse> actualizar(@PathVariable Long id, @Valid @RequestBody CuestionarioRequest request) {
        CuestionarioResponse response = cuestionarioService.actualizar(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar cuestionario", description = "Elimina un cuestionario y sus preguntas")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        cuestionarioService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/estado")
    @Operation(summary = "Cambiar estado", description = "Activa o desactiva un cuestionario")
    public ResponseEntity<CuestionarioResponse> cambiarEstado(@PathVariable Long id, @RequestParam Boolean activo) {
        CuestionarioResponse response = cuestionarioService.cambiarEstado(id, activo);
        return ResponseEntity.ok(response);
    }
}