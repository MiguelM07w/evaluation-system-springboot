package edu.utvt.evaluationsystem.data.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "evaluacion", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"id_estudiante", "id_docente", "id_cuestionario"})
})
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Evaluacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_evaluacion")
    private Long id;

    @Column(name = "puntaje_final", nullable = false, precision = 5, scale = 2)
    private BigDecimal puntajeFinal;

    @Column(name = "comentario_general", columnDefinition = "TEXT")
    private String comentarioGeneral;

    @Column(name = "fecha_evaluacion")
    private LocalDateTime fechaEvaluacion;

    // Muchas evaluaciones pertenecen a un estudiante
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_estudiante", nullable = false)
    private Estudiante estudiante;

    // Muchas evaluaciones pertenecen a un docente
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_docente", nullable = false)
    private Docente docente;

    // Muchas evaluaciones usan un cuestionario
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_cuestionario", nullable = false)
    private Cuestionario cuestionario;

    // Una evaluacion tiene muchas respuestas
    @OneToMany(mappedBy = "evaluacion", cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
    private List<Respuesta> respuestas = new ArrayList<>();

    @PrePersist
    protected void onCreate() {
        this.fechaEvaluacion = LocalDateTime.now();
    }

    // Metodo para calcular el puntaje final
    public void calcularPuntajeFinal() {
        if (respuestas == null || respuestas.isEmpty()) {
            this.puntajeFinal = BigDecimal.ZERO;
            return;
        }

        double suma = respuestas.stream()
                .mapToInt(Respuesta::getCalificacion)
                .sum();

        double promedio = suma / respuestas.size();
        // Convertir de escala 1-5 a 0-100
        double puntaje = (promedio / 5.0) * 100;

        this.puntajeFinal = BigDecimal.valueOf(puntaje).setScale(2, java.math.RoundingMode.HALF_UP);
    }
}