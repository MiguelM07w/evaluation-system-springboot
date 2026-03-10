package edu.utvt.evaluationsystem.data.repositories;

import edu.utvt.evaluationsystem.data.entities.Evaluacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EvaluacionRepository extends JpaRepository<Evaluacion, Long> {
    List<Evaluacion> findByEstudianteId(Long estudianteId);
    List<Evaluacion> findByDocenteId(Long docenteId);
    List<Evaluacion> findByCuestionarioId(Long cuestionarioId);
    Optional<Evaluacion> findByEstudianteIdAndDocenteIdAndCuestionarioId(
            Long estudianteId, Long docenteId, Long cuestionarioId);
    boolean existsByEstudianteIdAndDocenteIdAndCuestionarioId(
            Long estudianteId, Long docenteId, Long cuestionarioId);
}