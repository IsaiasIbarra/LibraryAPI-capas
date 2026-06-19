package com.Isaias.library_mgt_capas.application.dto.libros.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

// Lombok Anotaciones
//@Builder
//@AllArgsConstructor
//@NoArgsConstructor
@Schema(description = "DTO para la creación o actualización del libro")
@Getter
@Setter
public class LibroRequestDto {

    @Schema(description = "Titulo oficial de la obra literaria", example = "La ciudad y los perros")
    @NotBlank(message = "El titulo del libro es obligatorio")
    @Size(min = 3, max = 150, message = "El titulo debe tener entre 3 y 100 caracteres")
    private String titulo;

    @Schema(description = "Código internacional único del libro", example = "978-61-250-2072-7")
    @NotBlank(message = "El isbn del libro es obligatorio")
    @Size(min = 3, max = 20, message = "El isbn debe tener entre 3 y 20 caracteres")
    private String isbn;

    @Schema(description = "Identificador del autor asociado al libro", example = "1")
    @NotNull(message = "El  id del autor es obligatorio")
    @Positive(message = "El id del autor debe ser mayor a 0")
    private Long autorId;
}
