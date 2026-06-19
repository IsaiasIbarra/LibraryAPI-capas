package com.Isaias.library_mgt_capas.expose.controller;

import com.Isaias.library_mgt_capas.application.dto.libros.request.LibroRequestDto;
import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroResponseDto;
import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroSimpleDto;
import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroSummaryDto;
import java.util.List;
import org.springframework.http.ResponseEntity;

public interface ILibroController {

    ResponseEntity<List<LibroSummaryDto>> getAll();

    ResponseEntity<List<LibroResponseDto>> findAllWithPrestamos();

    ResponseEntity<LibroSimpleDto> getById(Long id);

    ResponseEntity<List<LibroSimpleDto>> getAllByAutorId(Long autorId);

    ResponseEntity<LibroSummaryDto> post(LibroRequestDto libroRequest);

    ResponseEntity<LibroSummaryDto> put(Long id, LibroRequestDto libroRequest);

    ResponseEntity<Void> deleteById(Long id);
}
