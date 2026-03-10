package edu.utvt.evaluationsystem;

import edu.utvt.evaluationsystem.data.entities.Cuestionario;
import edu.utvt.evaluationsystem.data.entities.Pregunta;
import edu.utvt.evaluationsystem.data.repositories.CuestionarioRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import java.util.ArrayList;


@SpringBootTest
public class CuestionarioTests {

    @Autowired
    private CuestionarioRepository cuestionarioRepository;

    @Test
    @Transactional
    @Rollback(false)
    void crearCuestionario() {
        Cuestionario cuestionario = new Cuestionario();
        cuestionario.setTitulo("Encuesta de Satisfaccion Academica - Mayo 2026");
        cuestionario.setDescripcion("Instrumento oficial para medir la calidad del proceso de ensenanza-aprendizaje en la UTVT");
        cuestionario.setPeriodoAcademico("Mayo - Agosto 2026");
        cuestionario.setPreguntas(new ArrayList<>());

        Pregunta p1 = new Pregunta();
        p1.setTexto("El profesor demuestra preparacion y organizacion en cada sesion de clase");
        p1.setOrden(1);
        p1.setCuestionario(cuestionario);

        Pregunta p2 = new Pregunta();
        p2.setTexto("Las explicaciones del docente son claras y facilitan la comprension de los temas");
        p2.setOrden(2);
        p2.setCuestionario(cuestionario);

        Pregunta p3 = new Pregunta();
        p3.setTexto("El docente utiliza ejemplos practicos que ayudan a entender mejor la teoria");
        p3.setOrden(3);
        p3.setCuestionario(cuestionario);

        Pregunta p4 = new Pregunta();
        p4.setTexto("El profesor fomenta un ambiente de respeto y participacion en el aula");
        p4.setOrden(4);
        p4.setCuestionario(cuestionario);

        Pregunta p5 = new Pregunta();
        p5.setTexto("El docente cumple puntualmente con los horarios de inicio y fin de clase");
        p5.setOrden(5);
        p5.setCuestionario(cuestionario);

        Pregunta p6 = new Pregunta();
        p6.setTexto("Los materiales y recursos proporcionados son utiles para el aprendizaje");
        p6.setOrden(6);
        p6.setCuestionario(cuestionario);

        Pregunta p7 = new Pregunta();
        p7.setTexto("El profesor atiende dudas y brinda asesoria cuando se le solicita");
        p7.setOrden(7);
        p7.setCuestionario(cuestionario);

        Pregunta p8 = new Pregunta();
        p8.setTexto("Las evaluaciones y criterios de calificacion son claros y justos");
        p8.setOrden(8);
        p8.setCuestionario(cuestionario);

        Pregunta p9 = new Pregunta();
        p9.setTexto("El docente retroalimenta oportunamente los trabajos y examenes");
        p9.setOrden(9);
        p9.setCuestionario(cuestionario);

        Pregunta p10 = new Pregunta();
        p10.setTexto("Considero que el docente contribuye significativamente a mi formacion profesional");
        p10.setOrden(10);
        p10.setCuestionario(cuestionario);

        cuestionario.getPreguntas().add(p1);
        cuestionario.getPreguntas().add(p2);
        cuestionario.getPreguntas().add(p3);
        cuestionario.getPreguntas().add(p4);
        cuestionario.getPreguntas().add(p5);
        cuestionario.getPreguntas().add(p6);
        cuestionario.getPreguntas().add(p7);
        cuestionario.getPreguntas().add(p8);
        cuestionario.getPreguntas().add(p9);
        cuestionario.getPreguntas().add(p10);

        cuestionarioRepository.save(cuestionario);

        System.out.println("========== CUESTIONARIO CREADO ==========");
        System.out.println("ID: " + cuestionario.getId());
        System.out.println("Titulo: " + cuestionario.getTitulo());
        System.out.println("Preguntas: " + cuestionario.getPreguntas().size());
        cuestionario.getPreguntas().forEach(p -> {
            System.out.println("  " + p.getOrden() + ". " + p.getTexto());
        });
    }

    // ==================== LEER ====================

    @Test
    void listarCuestionariosConPreguntas() {
        System.out.println("========== CUESTIONARIOS ==========");
        cuestionarioRepository.findAll().forEach(c -> {
            System.out.println("\nID: " + c.getId());
            System.out.println("Titulo: " + c.getTitulo());
            System.out.println("Descripcion: " + c.getDescripcion());
            System.out.println("Periodo: " + c.getPeriodoAcademico());
            System.out.println("Activo: " + c.getActivo());
            System.out.println("Fecha Creacion: " + c.getFechaCreacion());

            System.out.println("\nPreguntas (" + c.getPreguntas().size() + "):");
            c.getPreguntas().forEach(p -> {
                System.out.println("  " + p.getOrden() + ". " + p.getTexto());
            });
            System.out.println("------------------------------------------");
        });
    }

    @Test
    void listarCuestionariosActivos() {
        System.out.println("========== CUESTIONARIOS ACTIVOS ==========");
        cuestionarioRepository.findByActivoTrue().forEach(c -> {
            System.out.println("- " + c.getTitulo());
            System.out.println("  Periodo: " + c.getPeriodoAcademico());
            System.out.println("  Preguntas: " + c.getPreguntas().size());
        });
    }

    // ==================== ACTIVAR/DESACTIVAR ====================

    @Test
    @Transactional
    @Rollback(false)
    void activarCuestionario() {
        if (cuestionarioRepository.count() > 0) {
            Cuestionario cuestionario = cuestionarioRepository.findAll().getFirst();
            cuestionario.setActivo(true);
            cuestionarioRepository.save(cuestionario);
            System.out.println("Cuestionario activado: " + cuestionario.getTitulo());
        }
    }
}