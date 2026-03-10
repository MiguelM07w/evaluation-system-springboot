package edu.utvt.evaluationsystem.data.repositories;

import edu.utvt.evaluationsystem.data.entities.Respuesta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RespuestaRepository extends JpaRepository<Respuesta, Long> {
    List<Respuesta> findByEvaluacionId(Long evaluacionId);
}