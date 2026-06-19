package com.Isaias.library_mgt_capas.application.service;


import com.Isaias.library_mgt_capas.application.dto.prestamos.request.PrestamoRequestDto;
import com.Isaias.library_mgt_capas.application.dto.prestamos.response.PrestamoResponseDto;
import com.Isaias.library_mgt_capas.application.dto.prestamos.response.PrestamoSimpleDto;
import com.Isaias.library_mgt_capas.application.dto.prestamos.response.PrestamoSummaryDto;
import java.util.List;

public interface PrestamoService {
    List<PrestamoSummaryDto> findAll();

    List<PrestamoResponseDto> findAllByLibroId(Long libroId);

    PrestamoSimpleDto findById(Long id);

    PrestamoSummaryDto create(PrestamoRequestDto prestamoRequest);

    PrestamoSummaryDto update(Long id, PrestamoRequestDto prestamoRequest);

    void deleteById(Long id);
}
