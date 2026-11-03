package com.portafolio.elearning_api.models; // Asegúrate de que coincida con tu ruta real

import jakarta.persistence.*;
import lombok.Data;

@Data // Magia de Lombok: Genera getters, setters, toString y constructores por debajo
@Entity
@Table(name = "cursos")
public class Curso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(length = 255)
    private String descripcion;

    @Column(name = "cupos_maximos", nullable = false)
    private Integer cuposMaximos;

    @Column(name = "cupos_disponibles", nullable = false)
    private Integer cuposDisponibles;
}