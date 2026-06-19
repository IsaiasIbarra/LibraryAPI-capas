package com.Isaias.library_mgt_capas.persistence.repository;

import com.Isaias.library_mgt_capas.persistence.entity.Prestamo;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PrestamoRepository extends JpaRepository<Prestamo, Long> {
    List<Prestamo> findAllByLibroId(Long libroId);

}
