package com.Isaias.library_mgt_capas.persistence.repository;

import com.Isaias.library_mgt_capas.persistence.entity.Libro;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepository extends JpaRepository<Libro, Long> {

    List<Libro> findAllByAutorId(Long autorId);
}
