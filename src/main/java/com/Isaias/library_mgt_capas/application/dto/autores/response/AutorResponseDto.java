package com.Isaias.library_mgt_capas.application.dto.autores.response;

import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroSmallDto;
import java.util.List;
import lombok.*;

// Lombok Anotaciones
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AutorResponseDto {

    private Long id;
    private String nombre;
    private String nacionalidad;

    private List<LibroSmallDto> libros;
}
