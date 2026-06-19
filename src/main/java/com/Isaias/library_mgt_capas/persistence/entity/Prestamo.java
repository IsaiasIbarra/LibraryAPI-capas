package com.Isaias.library_mgt_capas.persistence.entity;

import jakarta.persistence.*;
import java.sql.Timestamp;
import lombok.*;

// Lombok Anotaciones
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

//Jpa Anotaciónes
@Entity
@Table(name = "prestamos")
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "fecha_inicio", nullable = false)
    private Timestamp fechaInicio;

    @Column(name = "socio_nombre", nullable = false, length = 150)
    private String socioNombre;

    @Column(name = "libro_id", nullable = false)
    private Long libroId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "libro_id", insertable = false, updatable = false)
    private Libro libro;

}
