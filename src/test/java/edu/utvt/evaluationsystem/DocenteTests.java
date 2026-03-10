package edu.utvt.evaluationsystem;

import edu.utvt.evaluationsystem.data.entities.Docente;
import edu.utvt.evaluationsystem.data.repositories.DocenteRepository;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import java.time.LocalDate;

@SpringBootTest
public class DocenteTests {

    @Autowired
    private DocenteRepository docenteRepository;

    @Test
    @Transactional
    @Rollback(false)
    void crearDocentes() {
        Docente d1 = new Docente();
        d1.setNumeroEmpleado("PROF2026001");
        d1.setNombre("Fernando");
        d1.setApellido("Reyes Ibarra");
        d1.setCorreo("fernando.reyes@utvt.edu.mx");
        d1.setDepartamento("Tecnologias de la Informacion");
        d1.setEspecialidad("Inteligencia Artificial y Machine Learning");
        d1.setFechaContratacion(LocalDate.of(2017, 2, 1));

        Docente d2 = new Docente();
        d2.setNumeroEmpleado("PROF2026002");
        d2.setNombre("Adriana");
        d2.setApellido("Lozano Fuentes");
        d2.setCorreo("adriana.lozano@utvt.edu.mx");
        d2.setDepartamento("Tecnologias de la Informacion");
        d2.setEspecialidad("Desarrollo de Aplicaciones Web");
        d2.setFechaContratacion(LocalDate.of(2019, 8, 15));

        Docente d3 = new Docente();
        d3.setNumeroEmpleado("PROF2026003");
        d3.setNombre("Hector");
        d3.setApellido("Miranda Solano");
        d3.setCorreo("hector.miranda@utvt.edu.mx");
        d3.setDepartamento("Tecnologias de la Informacion");
        d3.setEspecialidad("Ciberseguridad y Redes");
        d3.setFechaContratacion(LocalDate.of(2016, 1, 10));

        Docente d4 = new Docente();
        d4.setNumeroEmpleado("PROF2026004");
        d4.setNombre("Claudia");
        d4.setApellido("Cervantes Mora");
        d4.setCorreo("claudia.cervantes@utvt.edu.mx");
        d4.setDepartamento("Ciencias Basicas");
        d4.setEspecialidad("Algebra Lineal y Calculo Vectorial");
        d4.setFechaContratacion(LocalDate.of(2014, 8, 20));

        Docente d5 = new Docente();
        d5.setNumeroEmpleado("PROF2026005");
        d5.setNombre("Eduardo");
        d5.setApellido("Pena Valencia");
        d5.setCorreo("eduardo.pena@utvt.edu.mx");
        d5.setDepartamento("Ciencias Basicas");
        d5.setEspecialidad("Fisica Aplicada y Mecanica");
        d5.setFechaContratacion(LocalDate.of(2018, 3, 5));

        Docente d6 = new Docente();
        d6.setNumeroEmpleado("PROF2026006");
        d6.setNombre("Monica");
        d6.setApellido("Sandoval Duran");
        d6.setCorreo("monica.sandoval@utvt.edu.mx");
        d6.setDepartamento("Administracion y Negocios");
        d6.setEspecialidad("Gestion Empresarial y Liderazgo");
        d6.setFechaContratacion(LocalDate.of(2020, 6, 1));

        docenteRepository.save(d1);
        docenteRepository.save(d2);
        docenteRepository.save(d3);
        docenteRepository.save(d4);
        docenteRepository.save(d5);
        docenteRepository.save(d6);

        System.out.println("========== DOCENTES CREADOS ==========");
        System.out.println("Total: " + docenteRepository.count());
        docenteRepository.findAll().forEach(d -> {
            System.out.println("- " + d.getNumeroEmpleado() + " | " + d.getNombre() + " " + d.getApellido());
            System.out.println("  Especialidad: " + d.getEspecialidad());
        });
    }

    @Test
    @Transactional
    @Rollback(false)
    void crearMultiplesDocentes() {
        Docente d1 = new Docente();
        d1.setNumeroEmpleado("EMP002");
        d1.setNombre("Laura");
        d1.setApellido("Hernandez");
        d1.setCorreo("laura.hernandez@universidad.edu");
        d1.setDepartamento("Ciencias Basicas");
        d1.setEspecialidad("Matematicas");
        d1.setFechaContratacion(LocalDate.of(2018, 8, 1));

        Docente d2 = new Docente();
        d2.setNumeroEmpleado("EMP003");
        d2.setNombre("Miguel");
        d2.setApellido("Sanchez");
        d2.setCorreo("miguel.sanchez@universidad.edu");
        d2.setDepartamento("Ingenieria");
        d2.setEspecialidad("Bases de Datos");
        d2.setFechaContratacion(LocalDate.of(2019, 3, 10));

        Docente d3 = new Docente();
        d3.setNumeroEmpleado("EMP004");
        d3.setNombre("Patricia");
        d3.setApellido("Ramirez");
        d3.setCorreo("patricia.ramirez@universidad.edu");
        d3.setDepartamento("Administracion");
        d3.setEspecialidad("Finanzas");
        d3.setFechaContratacion(LocalDate.of(2021, 6, 20));

        docenteRepository.save(d1);
        docenteRepository.save(d2);
        docenteRepository.save(d3);

        System.out.println("Total de docentes: " + docenteRepository.count());
    }

    // ==================== LEER ====================

    @Test
    void listarDocentes() {
        System.out.println("========== LISTA DE DOCENTES ==========");
        docenteRepository.findAll().forEach(d -> {
            System.out.println("ID: " + d.getId());
            System.out.println("No. Empleado: " + d.getNumeroEmpleado());
            System.out.println("Nombre: " + d.getNombre() + " " + d.getApellido());
            System.out.println("Departamento: " + d.getDepartamento());
            System.out.println("Especialidad: " + d.getEspecialidad());
            System.out.println("Activo: " + d.getActivo());
            System.out.println("------------------------------------------");
        });
    }

    @Test
    void buscarPorNumeroEmpleado() {
        docenteRepository.findByNumeroEmpleado("EMP001").ifPresentOrElse(
                d -> System.out.println("Encontrado: " + d.getNombre() + " " + d.getApellido()),
                () -> System.out.println("No encontrado")
        );
    }

    // ==================== ACTUALIZAR ====================

    @Test
    @Transactional
    @Rollback(false)
    void actualizarDocente() {
        if (docenteRepository.count() > 0) {
            Docente docente = docenteRepository.findAll().getFirst();

            System.out.println("Antes - Especialidad: " + docente.getEspecialidad());

            docente.setEspecialidad("Arquitectura de Software");
            docenteRepository.save(docente);

            System.out.println("Despues - Especialidad: " + docente.getEspecialidad());
        }
    }

    // ==================== DESACTIVAR ====================

    @Test
    @Transactional
    @Rollback(false)
    void desactivarDocente() {
        if (docenteRepository.count() > 0) {
            Docente docente = docenteRepository.findAll().getLast();

            docente.setActivo(false);
            docenteRepository.save(docente);

            System.out.println("Docente desactivado: " + docente.getNombre());
        }
    }

    // ==================== ELIMINAR ====================

    @Test
    @Transactional
    @Rollback(false)
    void eliminarDocente() {
        if (docenteRepository.count() > 0) {
            Docente docente = docenteRepository.findAll().getLast();
            String nombre = docente.getNombre() + " " + docente.getApellido();

            docenteRepository.delete(docente);

            System.out.println("Docente eliminado: " + nombre);
        }
    }
}