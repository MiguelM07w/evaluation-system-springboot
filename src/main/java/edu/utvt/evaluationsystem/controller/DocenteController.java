package edu.utvt.evaluationsystem.controller;

import edu.utvt.evaluationsystem.dto.request.DocenteRequest;
import edu.utvt.evaluationsystem.dto.response.DocenteResponse;
import edu.utvt.evaluationsystem.service.DocenteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/docentes")
@RequiredArgsConstructor
@Tag(name = "Docentes", description = "API para gestionar docentes (evaluados)")
public class DocenteController {

    private final DocenteService docenteService;

    @PostMapping
    @Operation(summary = "Crear docente", description = "Crea un nuevo docente en el sistema")
    public ResponseEntity<DocenteResponse> crear(@Valid @RequestBody DocenteRequest request) {
        DocenteResponse response = docenteService.crear(request);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Obtener todos", description = "Obtiene la lista de todos los docentes")
    public ResponseEntity<List<DocenteResponse>> obtenerTodos() {
        List<DocenteResponse> response = docenteService.obtenerTodos();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener por ID", description = "Obtiene un docente por su ID")
    public ResponseEntity<DocenteResponse> obtenerPorId(@PathVariable Long id) {
        DocenteResponse response = docenteService.obtenerPorId(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/empleado/{numeroEmpleado}")
    @Operation(summary = "Obtener por numero de empleado", description = "Obtiene un docente por su numero de empleado")
    public ResponseEntity<DocenteResponse> obtenerPorNumeroEmpleado(@PathVariable String numeroEmpleado) {
        DocenteResponse response = docenteService.obtenerPorNumeroEmpleado(numeroEmpleado);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar docente", description = "Actualiza los datos de un docente")
    public ResponseEntity<DocenteResponse> actualizar(@PathVariable Long id, @Valid @RequestBody DocenteRequest request) {
        DocenteResponse response = docenteService.actualizar(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar docente", description = "Elimina un docente del sistema")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        docenteService.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/estado")
    @Operation(summary = "Cambiar estado", description = "Activa o desactiva un docente")
    public ResponseEntity<DocenteResponse> cambiarEstado(@PathVariable Long id, @RequestParam Boolean activo) {
        DocenteResponse response = docenteService.cambiarEstado(id, activo);
        return ResponseEntity.ok(response);
    }
}