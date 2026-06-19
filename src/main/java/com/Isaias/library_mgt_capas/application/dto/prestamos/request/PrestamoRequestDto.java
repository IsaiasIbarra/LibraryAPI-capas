package com.Isaias.library_mgt_capas.application.dto.prestamos.request;

import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroSmallDto;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import java.sql.Timestamp;
import lombok.Getter;
import lombok.Setter;

// Lombok Anotaciones
//@Builder
//@AllArgsConstructor
//@NoArgsConstructor
@Schema(description = "DTO para la creación o actualización del préstamo")
@Getter
@Setter
public class PrestamoRequestDto {

    @Schema(description = "Nombre de la persona que solicita el préstamo", example = "Juan Lopez")
    @NotBlank(message = "El nombre del socio es obligatorio")
    @Size(min = 3, max = 100, message = "El nombre del socio debe tener entre 3 y 100 caracteres")
    private String socioNombre;

    @Schema(description = "La fecha en la que inicia el préstamo", example = "2026-06-09")
    @NotNull(message = "La fecha de inicio es obligatorio")
    private Timestamp fechaInicio;

    @Schema(description = "Identificador del autor asociado al préstamo", example = "1")
    @NotNull(message = "El  id del libro es obligatorio")
    @Positive(message = "El id del libro debe ser mayor a 0")
    private Long libroId;
}
