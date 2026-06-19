package com.Isaias.library_mgt_capas.application.dto.libros.response;

import lombok.*;

// Lombok Anotaciones
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LibroSummaryDto {

    private Long id;
    private String titulo;
    private String isbn;
    private Long autorId;
}
