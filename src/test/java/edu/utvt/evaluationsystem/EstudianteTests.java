package edu.utvt.evaluationsystem;

import edu.utvt.evaluationsystem.data.entities.Estudiante;
import edu.utvt.evaluationsystem.data.repositories.EstudianteRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

@SpringBootTest
public class EstudianteTests {

    @Autowired
    private EstudianteRepository estudianteRepository;

    @Test
    @Transactional
    @Rollback(false)
    void crearEstudiantes() {
        Estudiante e1 = new Estudiante();
        e1.setMatricula("EST2026A001");
        e1.setNombre("Leonardo");
        e1.setApellido("Vargas Medina");
        e1.setCorreo("leonardo.vargas@utvt.edu.mx");
        e1.setSemestre(5);
        e1.setCarrera("Ingenieria en Desarrollo de Software");

        Estudiante e2 = new Estudiante();
        e2.setMatricula("EST2026A002");
        e2.setNombre("Isabella");
        e2.setApellido("Rios Contreras");
        e2.setCorreo("isabella.rios@utvt.edu.mx");
        e2.setSemestre(3);
        e2.setCarrera("Ingenieria en Desarrollo de Software");

        Estudiante e3 = new Estudiante();
        e3.setMatricula("EST2026A003");
        e3.setNombre("Mateo");
        e3.setApellido("Cruz Delgado");
        e3.setCorreo("mateo.cruz@utvt.edu.mx");
        e3.setSemestre(7);
        e3.setCarrera("Ingenieria Industrial");

        Estudiante e4 = new Estudiante();
        e4.setMatricula("EST2026A004");
        e4.setNombre("Regina");
        e4.setApellido("Ortiz Paredes");
        e4.setCorreo("regina.ortiz@utvt.edu.mx");
        e4.setSemestre(2);
        e4.setCarrera("Licenciatura en Administracion");

        Estudiante e5 = new Estudiante();
        e5.setMatricula("EST2026A005");
        e5.setNombre("Santiago");
        e5.setApellido("Herrera Villanueva");
        e5.setCorreo("santiago.herrera@utvt.edu.mx");
        e5.setSemestre(6);
        e5.setCarrera("Ingenieria en Mecatronica");

        Estudiante e6 = new Estudiante();
        e6.setMatricula("EST2026A006");
        e6.setNombre("Valeria");
        e6.setApellido("Nunez Espinosa");
        e6.setCorreo("valeria.nunez@utvt.edu.mx");
        e6.setSemestre(4);
        e6.setCarrera("Ingenieria en Energias Renovables");

        Estudiante e7 = new Estudiante();
        e7.setMatricula("EST2026A007");
        e7.setNombre("Daniel");
        e7.setApellido("Aguilar Rojas");
        e7.setCorreo("daniel.aguilar@utvt.edu.mx");
        e7.setSemestre(8);
        e7.setCarrera("Ingenieria en Desarrollo de Software");

        Estudiante e8 = new Estudiante();
        e8.setMatricula("EST2026A008");
        e8.setNombre("Mariana");
        e8.setApellido("Campos Guerrero");
        e8.setCorreo("mariana.campos@utvt.edu.mx");
        e8.setSemestre(5);
        e8.setCarrera("Ingenieria Industrial");

        estudianteRepository.save(e1);
        estudianteRepository.save(e2);
        estudianteRepository.save(e3);
        estudianteRepository.save(e4);
        estudianteRepository.save(e5);
        estudianteRepository.save(e6);
        estudianteRepository.save(e7);
        estudianteRepository.save(e8);

        System.out.println("========== ESTUDIANTES CREADOS ==========");
        System.out.println("Total: " + estudianteRepository.count());
        estudianteRepository.findAll().forEach(e -> {
            System.out.println("- " + e.getMatricula() + " | " + e.getNombre() + " " + e.getApellido());
        });
    }
    // ==================== LEER ====================

    @Test
    void listarEstudiantes() {
        System.out.println("========== LISTA DE ESTUDIANTES ==========");
        estudianteRepository.findAll().forEach(e -> {
            System.out.println("ID: " + e.getId());
            System.out.println("Matricula: " + e.getMatricula());
            System.out.println("Nombre: " + e.getNombre() + " " + e.getApellido());
            System.out.println("Correo: " + e.getCorreo());
            System.out.println("Carrera: " + e.getCarrera());
            System.out.println("Semestre: " + e.getSemestre());
            System.out.println("Activo: " + e.getActivo());
            System.out.println("------------------------------------------");
        });
    }

    @Test
    void buscarPorMatricula() {
        estudianteRepository.findByMatricula("2024001").ifPresentOrElse(
                e -> System.out.println("Encontrado: " + e.getNombre() + " " + e.getApellido()),
                () -> System.out.println("No encontrado")
        );
    }

    // ==================== ACTUALIZAR ====================

    @Test
    @Transactional
    @Rollback(false)
    void actualizarEstudiante() {
        if (estudianteRepository.count() > 0) {
            Estudiante estudiante = estudianteRepository.findAll().getFirst();

            System.out.println("Antes - Semestre: " + estudiante.getSemestre());

            estudiante.setSemestre(estudiante.getSemestre() + 1);
            estudianteRepository.save(estudiante);

            System.out.println("Despues - Semestre: " + estudiante.getSemestre());
        }
    }

    // ==================== DESACTIVAR ====================

    @Test
    @Transactional
    @Rollback(false)
    void desactivarEstudiante() {
        if (estudianteRepository.count() > 0) {
            Estudiante estudiante = estudianteRepository.findAll().getLast();

            estudiante.setActivo(false);
            estudianteRepository.save(estudiante);

            System.out.println("Estudiante desactivado: " + estudiante.getNombre());
        }
    }

    // ==================== ELIMINAR ====================

    @Test
    @Transactional
    @Rollback(false)
    void eliminarEstudiante() {
        if (estudianteRepository.count() > 0) {
            Estudiante estudiante = estudianteRepository.findAll().getLast();
            String nombre = estudiante.getNombre() + " " + estudiante.getApellido();

            estudianteRepository.delete(estudiante);

            System.out.println("Estudiante eliminado: " + nombre);
        }
    }
}