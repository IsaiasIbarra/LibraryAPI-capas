package com.Isaias.library_mgt_capas.expose.controller.impl;

import com.Isaias.library_mgt_capas.application.dto.autores.request.AutorRequestDto;
import com.Isaias.library_mgt_capas.application.dto.autores.response.AutorResponseDto;
import com.Isaias.library_mgt_capas.application.dto.autores.response.AutorSimpleDto;
import com.Isaias.library_mgt_capas.application.dto.autores.response.AutorSumaryDto;
import com.Isaias.library_mgt_capas.application.service.AutorService;
import com.Isaias.library_mgt_capas.expose.controller.IAutorController;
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

@Tag(name = "Autores", description = "Operaciones permitidas para la gestión de autores")
@RestController
@RequestMapping("api/v1/")
@RequiredArgsConstructor
public class AutorController implements IAutorController {

    private final AutorService autorService;

    @Operation(summary = "Listar autores", description = "Obtiene la lista completa de autores registrados.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.OK,
                    description = "Autores obtenido con éxito"
            ),
            @ApiResponse(
                    responseCode = StatusCode.INTERNAL_SERVER_ERROR,
                    description = "Error interno en el servidor",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("autores")
    public List<AutorSimpleDto> getAll() {
        return autorService.findAll();
    }

    @Operation(summary = "Listar autores con libros", description = "Obtiene la lista de los autores con sus libros.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.OK,
                    description = "Autores con libro obtenido con éxito"
            ),
            @ApiResponse(
                    responseCode = StatusCode.INTERNAL_SERVER_ERROR,
                    description = "Error interno en el servidor",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class))
            )
    })
    @GetMapping("autor/con-libros")
    public ResponseEntity<List<AutorResponseDto>> getAllWithLibros() {
        List<AutorResponseDto> autorResponse;
        autorResponse = autorService.findAllWithLibros();
        return ResponseEntity.ok(autorResponse);
    }

    @Operation(summary = "Consultar autor por el ID", description = "Busca y devuelve los detalles de un autor mediante su ID.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.OK,
                    description = "Autor Encontrado"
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
    @GetMapping("autor/{id}")
    public ResponseEntity<AutorResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(autorService.findById(id));
    }

    @Operation(summary = "Registrar autor", description = "Valida del JSON recibido y procesa su almacenamiento.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.CREATED,
                    description = "Autor registrado exitosamente"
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
    @PostMapping("autor")
    public ResponseEntity<AutorSumaryDto> post(@Valid @RequestBody AutorRequestDto autorRequest) {
        AutorSumaryDto postAutor;
        postAutor = autorService.create(autorRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
                             .body(postAutor);
    }

    @Operation(summary = "Actualizar autor", description = "Valida del JSON y el ID recibido y procesa su actualización.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.CREATED,
                    description = "Autor actualizado exitosamente"
            ),
            @ApiResponse(
                    responseCode = StatusCode.NOT_FOUND,
                    description = "El ID proporcionado no pertenece a ningún autor",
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
    @PutMapping("autor/{id}")
    public ResponseEntity<AutorSumaryDto> Put(@PathVariable Long id, @Valid @RequestBody AutorRequestDto autorRequest) {
        AutorSumaryDto putAutor;
        putAutor = autorService.update(id, autorRequest);
        return ResponseEntity.ok(putAutor);
    }

    @Operation(summary = "Eliminar autor", description = "Remueve del registro permanentemente mediante su ID.")
    @ApiResponses({
            @ApiResponse(
                    responseCode = StatusCode.NO_CONTENT,
                    description = "Autor Eliminado de los registros"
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
    @DeleteMapping("autor/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        autorService.deleteById(id);
        return ResponseEntity.noContent()
                             .build();
    }
}
