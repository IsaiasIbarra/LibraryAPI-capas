package com.Isaias.library_mgt_capas.application.dto.libros.response;

import com.Isaias.library_mgt_capas.application.dto.autores.response.AutorSmallDto;
import lombok.*;

// Lombok Anotaciones
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LibroSimpleDto {

    private Long id;
    private String titulo;
    private String isbn;

    private AutorSmallDto autor;
}
