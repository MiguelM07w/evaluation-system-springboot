package edu.utvt.evaluationsystem;

import edu.utvt.evaluationsystem.data.entities.*;
import edu.utvt.evaluationsystem.data.repositories.*;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import java.util.ArrayList;
import java.util.List;

@SpringBootTest
public class EvaluacionTests {

    @Autowired
    private EvaluacionRepository evaluacionRepository;

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Autowired
    private DocenteRepository docenteRepository;

    @Autowired
    private CuestionarioRepository cuestionarioRepository;

    @Test
    @Transactional
    @Rollback(false)
    void crearEvaluaciones() {
        List<Estudiante> estudiantes = estudianteRepository.findAll();
        List<Docente> docentes = docenteRepository.findAll();
        Cuestionario cuestionario = cuestionarioRepository.findByActivoTrue().stream().findFirst().orElse(null);

        if (estudiantes.size() < 4 || docentes.size() < 3 || cuestionario == null) {
            System.out.println("ERROR: Faltan datos. Ejecuta primero:");
            System.out.println("1. EstudianteTests.crearEstudiantes()");
            System.out.println("2. DocenteTests.crearDocentes()");
            System.out.println("3. CuestionarioTests.crearCuestionario()");
            System.out.println("4. CuestionarioTests.activarCuestionario()");
            return;
        }

        // Definir evaluaciones: {indiceEstudiante, indiceDocente, comentario, calificaciones}
        Object[][] datos = {
                {0, 0, "Excelente profesor, domina la inteligencia artificial como nadie. Sus clases son muy dinamicas y aprendo mucho.", new int[]{5,5,5,5,5,4,5,5,5,5}},
                {1, 0, "Muy buen docente, explica con claridad aunque los temas son complejos. Recomendado.", new int[]{5,4,5,5,4,4,5,4,4,5}},
                {2, 0, "Buen profesor, aunque a veces los proyectos son muy demandantes.", new int[]{4,4,4,5,5,4,4,4,4,4}},
                {0, 1, "La profesora de desarrollo web es increible. Sus proyectos son muy practicos.", new int[]{5,5,5,5,5,5,5,5,5,5}},
                {3, 1, "Excelente maestra, siempre actualizada con las ultimas tecnologias.", new int[]{5,5,4,5,4,5,5,4,5,5}},
                {4, 1, "Muy buena docente, aprendi mucho de React y Node.js en su clase.", new int[]{4,5,5,5,5,4,4,5,4,5}},
                {1, 2, "El profesor de ciberseguridad tiene mucha experiencia real. Sus casos de estudio son fascinantes.", new int[]{5,4,5,5,5,5,5,4,4,5}},
                {5, 2, "Excelente clase, aunque los examenes son bastante dificiles.", new int[]{4,4,4,5,5,4,3,4,4,4}},
                {2, 3, "La maestra de calculo explica muy bien, hace que las matematicas sean mas faciles.", new int[]{5,5,5,5,5,4,5,5,5,5}},
                {6, 3, "Muy buena profesora, siempre dispuesta a dar asesorias extra.", new int[]{5,4,5,5,4,4,5,5,4,5}},
                {3, 4, "El profesor de fisica es muy bueno, conecta la teoria con aplicaciones reales.", new int[]{4,4,5,5,5,4,4,4,4,4}},
                {7, 4, "Buen docente, aunque avanza algo rapido en algunos temas.", new int[]{4,3,4,5,4,3,4,4,3,4}},
                {4, 5, "La profesora de administracion es muy profesional y sus clases son interesantes.", new int[]{5,5,4,5,5,5,5,4,5,5}},
                {6, 5, "Excelente docente, aprendi mucho sobre liderazgo y gestion.", new int[]{5,4,5,5,4,4,5,5,4,5}},
                {0, 2, "Muy buen profesor de redes, las practicas de laboratorio son excelentes.", new int[]{5,4,5,5,5,5,4,4,5,5}},
                {7, 0, "El profesor de IA es muy bueno, aunque la materia es dificil de entender a veces.", new int[]{4,4,4,5,5,4,4,4,4,4}},
                {5, 1, "Excelente profesora de desarrollo web, muy paciente con las dudas.", new int[]{5,5,5,5,4,5,5,5,5,5}},
                {2, 5, "Buena clase de administracion, los casos de estudio son muy utiles.", new int[]{4,4,4,5,5,4,4,4,4,4}}
        };

        int creadas = 0;

        for (Object[] d : datos) {
            int iEst = (int) d[0];
            int iDoc = (int) d[1];
            String comentario = (String) d[2];
            int[] calificaciones = (int[]) d[3];

            if (iEst >= estudiantes.size() || iDoc >= docentes.size()) continue;

            Estudiante est = estudiantes.get(iEst);
            Docente doc = docentes.get(iDoc);

            if (evaluacionRepository.existsByEstudianteIdAndDocenteIdAndCuestionarioId(
                    est.getId(), doc.getId(), cuestionario.getId())) {
                continue;
            }

            Evaluacion evaluacion = new Evaluacion();
            evaluacion.setEstudiante(est);
            evaluacion.setDocente(doc);
            evaluacion.setCuestionario(cuestionario);
            evaluacion.setComentarioGeneral(comentario);
            evaluacion.setRespuestas(new ArrayList<>());

            int i = 0;
            for (Pregunta p : cuestionario.getPreguntas()) {
                Respuesta r = new Respuesta();
                r.setPregunta(p);
                r.setEvaluacion(evaluacion);
                r.setCalificacion(calificaciones[i % calificaciones.length]);
                evaluacion.getRespuestas().add(r);
                i++;
            }

            evaluacion.calcularPuntajeFinal();
            evaluacionRepository.save(evaluacion);
            creadas++;

            System.out.println("Creada: " + est.getNombre() + " -> " + doc.getNombre() + " = " + evaluacion.getPuntajeFinal() + "/100");
        }

        System.out.println("\n========== RESUMEN ==========");
        System.out.println("Evaluaciones creadas: " + creadas);
        System.out.println("Total en BD: " + evaluacionRepository.count());
    }

    @Test
    void listarEvaluaciones() {
        System.out.println("========== EVALUACIONES ==========");
        evaluacionRepository.findAll().forEach(e -> {
            System.out.println("ID: " + e.getId());
            System.out.println("Estudiante: " + e.getEstudiante().getNombre() + " " + e.getEstudiante().getApellido());
            System.out.println("Docente: " + e.getDocente().getNombre() + " " + e.getDocente().getApellido());
            System.out.println("Puntaje: " + e.getPuntajeFinal() + "/100");
            System.out.println("Respuestas: " + e.getRespuestas().size());
            System.out.println("------------------------------------------");
        });
        System.out.println("Total: " + evaluacionRepository.count());
    }

    @Test
    void rankingDocentes() {
        System.out.println("========== RANKING DE DOCENTES ==========\n");

        List<Object[]> ranking = new ArrayList<>();

        docenteRepository.findAll().forEach(doc -> {
            List<Evaluacion> evals = evaluacionRepository.findByDocenteId(doc.getId());
            if (!evals.isEmpty()) {
                double prom = evals.stream()
                        .mapToDouble(e -> e.getPuntajeFinal().doubleValue())
                        .average().orElse(0);
                ranking.add(new Object[]{doc, prom, evals.size()});
            }
        });

        ranking.sort((a, b) -> Double.compare((double) b[1], (double) a[1]));

        int pos = 1;
        for (Object[] r : ranking) {
            Docente d = (Docente) r[0];
            double prom = (double) r[1];
            int num = (int) r[2];

            String nivel;
            if (prom >= 90) nivel = "EXCELENTE";
            else if (prom >= 80) nivel = "MUY BUENO";
            else if (prom >= 70) nivel = "BUENO";
            else nivel = "REGULAR";

            System.out.println(pos + ". " + d.getNombre() + " " + d.getApellido());
            System.out.println("   Puntaje: " + String.format("%.2f", prom) + "/100 - " + nivel);
            System.out.println("   Evaluaciones: " + num);
            System.out.println("   Departamento: " + d.getDepartamento());
            System.out.println();
            pos++;
        }
    }

    @Test
    void contarRegistros() {
        System.out.println("========== CONTEO DE REGISTROS ==========");
        System.out.println("Estudiantes: " + estudianteRepository.count());
        System.out.println("Docentes: " + docenteRepository.count());
        System.out.println("Cuestionarios: " + cuestionarioRepository.count());
        System.out.println("Evaluaciones: " + evaluacionRepository.count());
    }
}