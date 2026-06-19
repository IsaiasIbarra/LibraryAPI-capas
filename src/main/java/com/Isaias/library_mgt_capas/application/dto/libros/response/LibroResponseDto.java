package com.Isaias.library_mgt_capas.application.dto.libros.response;

import com.Isaias.library_mgt_capas.application.dto.autores.response.AutorSmallDto;
import com.Isaias.library_mgt_capas.application.dto.prestamos.response.PrestamoSimpleDto;
import java.util.List;
import lombok.*;

// Lombok Anotaciones
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LibroResponseDto {
    private Long id;
    private String titulo;
    private String isbn;
    private Long autorId;

    private AutorSmallDto autor;
    private List<PrestamoSimpleDto> prestamos;
}
