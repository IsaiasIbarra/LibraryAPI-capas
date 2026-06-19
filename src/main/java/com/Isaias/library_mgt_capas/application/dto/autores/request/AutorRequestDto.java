package com.Isaias.library_mgt_capas.application.dto.autores.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

// Lombok Anotaciones
//@Builder
//@AllArgsConstructor
//@NoArgsConstructor
@Schema(description = "DTO para la creación o actualización del autor")
@Getter
@Setter
public class AutorRequestDto {

    @Schema(description = "Nombre completo del autor", example = "Mario Vargas Llosa")
    @NotBlank(message = "El nombre del autor es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
    private String nombre;

    @Schema(description = "País o region del autor", example = "Perú")
    @NotBlank(message = "La nacionalidad del autor es obligatorio")
    @Size(min = 3, max = 50, message = "La nacionalidad debe tener entre 3 y 50 caracteres")
    private String nacionalidad;
}
