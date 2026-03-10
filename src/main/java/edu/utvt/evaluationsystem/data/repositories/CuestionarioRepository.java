package edu.utvt.evaluationsystem.data.repositories;

import edu.utvt.evaluationsystem.data.entities.Cuestionario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CuestionarioRepository extends JpaRepository<Cuestionario, Long> {
    List<Cuestionario> findByActivoTrue();
    List<Cuestionario> findByPeriodoAcademico(String periodoAcademico);
}