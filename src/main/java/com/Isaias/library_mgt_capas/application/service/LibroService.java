package com.Isaias.library_mgt_capas.application.service;

import com.Isaias.library_mgt_capas.application.dto.libros.request.LibroRequestDto;
import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroResponseDto;
import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroSimpleDto;
import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroSummaryDto;
import java.util.List;

public interface LibroService {
    List<LibroSummaryDto> findAll();

    List<LibroResponseDto> findAllWithPrestamos();

    List<LibroSimpleDto> findAllByAutorId(Long autorId);

    LibroSimpleDto findById(Long id);

    LibroSummaryDto create(LibroRequestDto libroRequest);

    LibroSummaryDto update(Long id, LibroRequestDto libroRequest);

    void deleteById(Long id);
}
