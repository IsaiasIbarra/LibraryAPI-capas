package com.Isaias.library_mgt_capas.expose.controller.impl;

import com.Isaias.library_mgt_capas.application.dto.libros.request.LibroRequestDto;
import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroResponseDto;
import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroSimpleDto;
import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroSummaryDto;
import com.Isaias.library_mgt_capas.application.service.LibroService;
import com.Isaias.library_mgt_capas.expose.controller.ILibroController;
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

@Tag(name = "Libros", description = "Operaciones permitidas para la gestión de libros")
@RestController
@RequestMapping("api/v1/")
@RequiredArgsConstructor
public class LibroController implements ILibroController {

    private final LibroService libroService;

    @Operation(summary = "Listar libros", description = "Obtiene la lista completa de los libros registrados.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.OK,
                    description = "Libros obtenidos con éxito"
            ),
            @ApiResponse(
                    responseCode = StatusCode.INTERNAL_SERVER_ERROR,
                    description = "Error interno en el servidor",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("libros")
    public ResponseEntity<List<LibroSummaryDto>> getAll() {
        return ResponseEntity.ok(libroService.findAll());
    }

    @Operation(summary = "Listar libros con prestamos", description = "Obtiene la lista de los libros con sus prestamos.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.OK,
                    description = "Libros con prestamos obtenido con éxito"
            ),
            @ApiResponse(
                    responseCode = StatusCode.INTERNAL_SERVER_ERROR,
                    description = "Error interno en el servidor",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("libros/con-prestamos")
    public ResponseEntity<List<LibroResponseDto>> findAllWithPrestamos() {
        List<LibroResponseDto> libros;
        libros = libroService.findAllWithPrestamos();
        return ResponseEntity.ok(libros);
    }


    @Operation(summary = "Consultar libro por el ID", description = "Busca y devuelve los detalles de un libro mediante su ID.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.OK,
                    description = "Libro Encontrado"
            ),
            @ApiResponse(
                    responseCode = StatusCode.NOT_FOUND,
                    description = "El ID proporcionado no pertenece a ningún Libro",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = StatusCode.INTERNAL_SERVER_ERROR,
                    description = "Error interno en el servidor",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("libro/{id}")
    public ResponseEntity<LibroSimpleDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.findById(id));
    }

    @Operation(summary = "Consultar libros por el ID del autor", description = "Busca y devuelve los libros mediante el ID del autor.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.OK,
                    description = "Libro Encontrado"
            ),
            @ApiResponse(
                    responseCode = StatusCode.NOT_FOUND,
                    description = "El ID del autor proporcionado no pertenece a ningún Libro",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = StatusCode.INTERNAL_SERVER_ERROR,
                    description = "Error interno en el servidor",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("libros/con-autor/{autorId}")
    public ResponseEntity<List<LibroSimpleDto>> getAllByAutorId(@PathVariable Long autorId) {
        return ResponseEntity.ok(libroService.findAllByAutorId(autorId));
    }

    @Operation(summary = "Registrar libro", description = "Valida del JSON recibido y procesa su almacenamiento.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.CREATED,
                    description = "Libro registrado exitosamente"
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
    @PostMapping("libro")
    public ResponseEntity<LibroSummaryDto> post(@Valid @RequestBody LibroRequestDto libroRequest) {
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(libroService.create(libroRequest));
    }

    @Operation(summary = "Actualizar libro", description = "Valida del JSON y el ID recibido y procesa su actualización.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.CREATED,
                    description = "Libro actualizado exitosamente"
            ),
            @ApiResponse(
                    responseCode = StatusCode.NOT_FOUND,
                    description = "El ID proporcionado no pertenece a ningún libro",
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
    @PutMapping("libro/{id}")
    public ResponseEntity<LibroSummaryDto> put(@PathVariable Long id, @Valid @RequestBody LibroRequestDto libroRequest) {
        return ResponseEntity.ok(libroService.update(id, libroRequest));
    }

    @Operation(summary = "Eliminar libro", description = "Remueve del registro permanentemente mediante su ID.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.NO_CONTENT,
                    description = "Libro Eliminado de los registros"
            ),
            @ApiResponse(
                    responseCode = StatusCode.NOT_FOUND,
                    description = "El ID proporcionado no pertenece a ningún autor",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            ),
            @ApiResponse(
                    responseCode = StatusCode.INTERNAL_SERVER_ERROR,
                    description = "Error interno en el servidor",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @DeleteMapping("libro/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        libroService.deleteById(id);
        return ResponseEntity.noContent()
                             .build();
    }
}
