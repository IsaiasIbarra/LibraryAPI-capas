package com.Isaias.library_mgt_capas.persistence.entity;

import jakarta.persistence.*;
import java.io.Serializable;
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
@Table(name = "autores")
public class Autor implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 50)
    private String nacionalidad;

    @OneToMany(
            mappedBy = "autor",
            fetch = FetchType.LAZY,
            cascade = CascadeType.ALL // Para que elimine sus libros asociados al autor
    )
    private List<Libro> libros = new ArrayList<>();

}
