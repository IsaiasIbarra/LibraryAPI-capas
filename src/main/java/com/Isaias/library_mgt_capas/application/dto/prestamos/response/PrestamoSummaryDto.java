package com.Isaias.library_mgt_capas.application.dto.prestamos.response;

import java.sql.Timestamp;
import lombok.*;

// Lombok Anotaciones
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class PrestamoSummaryDto {
    private Long id;
    private Timestamp fechaInicio;
    private String socioNombre;
    private Long libroId;
}
