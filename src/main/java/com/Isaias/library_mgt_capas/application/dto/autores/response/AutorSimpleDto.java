package com.Isaias.library_mgt_capas.application.dto.autores.response;

import lombok.*;

// Lombok Anotaciones
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class AutorSimpleDto {
    private Long id;
    private String nombre;
    private String nacionalidad;
}

