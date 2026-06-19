package com.Isaias.library_mgt_capas.expose.controller.impl;

import com.Isaias.library_mgt_capas.application.dto.prestamos.request.PrestamoRequestDto;
import com.Isaias.library_mgt_capas.application.dto.prestamos.response.PrestamoResponseDto;
import com.Isaias.library_mgt_capas.application.dto.prestamos.response.PrestamoSimpleDto;
import com.Isaias.library_mgt_capas.application.dto.prestamos.response.PrestamoSummaryDto;
import com.Isaias.library_mgt_capas.application.service.PrestamoService;
import com.Isaias.library_mgt_capas.expose.controller.IPrestamoController;
import com.Isaias.library_mgt_capas.shared.constant.StatusCode;
import com.Isaias.library_mgt_capas.shared.exception.model.ArgumentNotValidError;
import com.Isaias.library_mgt_capas.shared.exception.model.ErrorResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Prestamos", description = "Operaciones permitidas para la gestión de prestamos")
@RestController
@RequestMapping("api/v1/")
@RequiredArgsConstructor
public class PrestamoController implements IPrestamoController {

    private final PrestamoService prestamoService;

    @Operation(summary = "Listar prestamos", description = "Obtiene la lista completa de los prestamos registrados.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.OK,
                    description = "Prestamos obtenidos con éxito"
            ),
            @ApiResponse(
                    responseCode = StatusCode.INTERNAL_SERVER_ERROR,
                    description = "Error interno en el servidor",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("prestamos")
    public ResponseEntity<List<PrestamoSummaryDto>> getAll() {
        return ResponseEntity.ok(prestamoService.findAll());
    }

    @Operation(summary = "Consultar préstamo por el ID", description = "Busca y devuelve los detalles de un préstamo mediante su ID.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.OK,
                    description = "Préstamo encontrado"
            ),
            @ApiResponse(
                    responseCode = StatusCode.NOT_FOUND,
                    description = "El ID proporcionado no pertenece a ningún préstamo",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = StatusCode.INTERNAL_SERVER_ERROR,
                    description = "Error interno en el servidor",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("prestamo/{id}")
    public ResponseEntity<PrestamoSimpleDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(prestamoService.findById(id));
    }

    @Operation(summary = "Consultar prestamos por el ID del libro", description = "Busca y devuelve los prestamos mediante el ID del libro.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.OK,
                    description = "Prestamos encontrados"
            ),
            @ApiResponse(
                    responseCode = StatusCode.NOT_FOUND,
                    description = "El ID del libro proporcionado no pertenece a ningún préstamo",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = StatusCode.INTERNAL_SERVER_ERROR,
                    description = "Error interno en el servidor",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("prestamos/libro/{libroId}")
    public ResponseEntity<List<PrestamoResponseDto>> geTdAllByLibroId(@PathVariable Long libroId) {
        return ResponseEntity.ok(prestamoService.findAllByLibroId(libroId));
    }

    @Operation(summary = "Registrar préstamo", description = "Valida del JSON recibido y procesa su almacenamiento.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.CREATED,
                    description = "Préstamo registrado exitosamente"
            ),
            @ApiResponse(
                    responseCode = StatusCode.BAD_REQUEST,
                    description = "Campos inválidos o violación de reglas de negocio",
                    content = @Content(schema = @Schema(implementation = ArgumentNotValidError.class))
            ),
            @ApiResponse(
                    responseCode = StatusCode.INTERNAL_SERVER_ERROR,
                    description = "Error interno en el servidor",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PostMapping("prestamo")
    public ResponseEntity<PrestamoSummaryDto> post(@Valid @RequestBody PrestamoRequestDto prestamoRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(prestamoService.create(prestamoRequest));
    }

    @Operation(summary = "Actualizar préstamo", description = "Valida del JSON y el ID recibido y procesa su actualización.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.OK,
                    description = "Préstamo actualizado exitosamente"
            ),
            @ApiResponse(
                    responseCode = StatusCode.NOT_FOUND,
                    description = "El ID proporcionado no pertenece a ningún préstamo",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = StatusCode.BAD_REQUEST,
                    description = "Campos inválidos o violación de reglas de negocio",
                    content = @Content(schema = @Schema(implementation = ArgumentNotValidError.class))
            ),
            @ApiResponse(
                    responseCode = StatusCode.INTERNAL_SERVER_ERROR,
                    description = "Error interno en el servidor",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @PutMapping("prestamo/{id}")
    public ResponseEntity<PrestamoSummaryDto> put(@PathVariable Long id, @Valid @RequestBody PrestamoRequestDto prestamoRequest) {
        return ResponseEntity.ok(prestamoService.update(id, prestamoRequest));
    }

    @Operation(summary = "Eliminar préstamo", description = "Remueve del registro permanentemente mediante su ID.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.NO_CONTENT,
                    description = "Préstamo eliminado de los registros"
            ),
            @ApiResponse(
                    responseCode = StatusCode.NOT_FOUND,
                    description = "El ID proporcionado no pertenece a ningún préstamo",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = StatusCode.INTERNAL_SERVER_ERROR,
                    description = "Error interno en el servidor",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @DeleteMapping("prestamo/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        prestamoService.deleteById(id);
        return ResponseEntity.noContent()
                             .build();
    }
}
