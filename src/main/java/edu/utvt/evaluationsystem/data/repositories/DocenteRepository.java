package edu.utvt.evaluationsystem.data.repositories;

import edu.utvt.evaluationsystem.data.entities.Docente;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DocenteRepository extends JpaRepository<Docente, Long> {
    Optional<Docente> findByNumeroEmpleado(String numeroEmpleado);
    Optional<Docente> findByCorreo(String correo);
    boolean existsByNumeroEmpleado(String numeroEmpleado);
    boolean existsByCorreo(String correo);
}