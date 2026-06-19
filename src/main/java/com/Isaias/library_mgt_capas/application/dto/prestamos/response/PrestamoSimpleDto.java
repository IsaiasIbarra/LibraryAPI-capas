package com.Isaias.library_mgt_capas.application.dto.prestamos.response;

import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroSimpleDto;
import java.sql.Timestamp;
import lombok.*;

// Lombok Anotaciones
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PrestamoSimpleDto {
    private Long id;
    private Timestamp fechaInicio;
    private String socioNombre;

//    private LibroSimpleDto libro;
}
