package com.Isaias.library_mgt_capas.persistence.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

// Lombok Anotaciones
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter

// Jpa Anotaciónes
@Entity
@Table(name = "libros")
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150)
    private String titulo;

    @Column(nullable = false, length = 20, unique = true)
    private String isbn;

    @Column(name = "autor_id", nullable = false)
    private Long autorId;

    // No se insertara ni actualizara
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "autor_id", insertable = false, updatable = false)
    private Autor autor;

    @OneToMany(
            mappedBy = "libro",
            cascade = CascadeType.ALL, // Para eliminar en cascada, todos los préstamos del libro
            fetch = FetchType.LAZY)
    private List<Prestamo> prestamos = new ArrayList<>();
}
