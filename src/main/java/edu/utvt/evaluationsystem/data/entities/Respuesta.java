package edu.utvt.evaluationsystem.data.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "respuesta", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"id_evaluacion", "id_pregunta"})
})
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Respuesta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_respuesta")
    private Long id;

    @Column(nullable = false)
    private Integer calificacion; // 1-5

    // Muchas respuestas pertenecen a una evaluacion
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_evaluacion", nullable = false)
    private Evaluacion evaluacion;

    // Muchas respuestas pertenecen a una pregunta
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_pregunta", nullable = false)
    private Pregunta pregunta;
}