package com.Isaias.library_mgt_capas.application.service;

import com.Isaias.library_mgt_capas.application.dto.autores.request.AutorRequestDto;
import com.Isaias.library_mgt_capas.application.dto.autores.response.AutorResponseDto;
import com.Isaias.library_mgt_capas.application.dto.autores.response.AutorSimpleDto;
import com.Isaias.library_mgt_capas.application.dto.autores.response.AutorSumaryDto;
import java.util.List;

public interface AutorService {
    List<AutorSimpleDto> findAll();

    List<AutorResponseDto> findAllWithLibros();

    AutorResponseDto findById(Long id);

    AutorSumaryDto create(AutorRequestDto autorRequest);

    AutorSumaryDto update(Long id, AutorRequestDto autorRequest);

    void deleteById(Long id);
}
