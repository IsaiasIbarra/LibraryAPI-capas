package com.Isaias.library_mgt_capas.application.dto.autores.response;

import lombok.*;

// Lombok Anotaciones
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AutorSmallDto {

    private Long id;
    private String nombre;
}
