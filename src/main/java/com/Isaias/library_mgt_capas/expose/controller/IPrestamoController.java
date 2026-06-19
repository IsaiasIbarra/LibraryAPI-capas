package com.Isaias.library_mgt_capas.expose.controller;

import com.Isaias.library_mgt_capas.application.dto.prestamos.request.PrestamoRequestDto;
import com.Isaias.library_mgt_capas.application.dto.prestamos.response.PrestamoResponseDto;
import com.Isaias.library_mgt_capas.application.dto.prestamos.response.PrestamoSimpleDto;
import com.Isaias.library_mgt_capas.application.dto.prestamos.response.PrestamoSummaryDto;
import java.util.List;
import org.springframework.http.ResponseEntity;

public interface IPrestamoController {

    ResponseEntity<List<PrestamoSummaryDto>> getAll();

    ResponseEntity<PrestamoSimpleDto> getById(Long id);

    ResponseEntity<List<PrestamoResponseDto>> geTdAllByLibroId(Long libroId);

    ResponseEntity<PrestamoSummaryDto> post(PrestamoRequestDto prestamoRequest);

    ResponseEntity<PrestamoSummaryDto> put(Long id, PrestamoRequestDto prestamoRequest);

    ResponseEntity<Void> deleteById(Long id);
}
