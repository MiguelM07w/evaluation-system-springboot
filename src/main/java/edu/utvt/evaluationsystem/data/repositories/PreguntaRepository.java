package edu.utvt.evaluationsystem.data.repositories;

import edu.utvt.evaluationsystem.data.entities.Pregunta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PreguntaRepository extends JpaRepository<Pregunta, Long> {
    List<Pregunta> findByCuestionarioIdOrderByOrdenAsc(Long cuestionarioId);
}