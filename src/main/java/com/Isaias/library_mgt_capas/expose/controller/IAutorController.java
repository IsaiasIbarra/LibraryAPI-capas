package com.Isaias.library_mgt_capas.expose.controller;

import com.Isaias.library_mgt_capas.application.dto.autores.request.AutorRequestDto;
import com.Isaias.library_mgt_capas.application.dto.autores.response.AutorResponseDto;
import com.Isaias.library_mgt_capas.application.dto.autores.response.AutorSimpleDto;
import com.Isaias.library_mgt_capas.application.dto.autores.response.AutorSumaryDto;
import java.util.List;
import org.springframework.http.ResponseEntity;

public interface IAutorController {
    List<AutorSimpleDto> getAll();

    ResponseEntity<List<AutorResponseDto>> getAllWithLibros();

    ResponseEntity<AutorResponseDto> getById(Long id);

    ResponseEntity<AutorSumaryDto> post(AutorRequestDto autorRequest);

    ResponseEntity<AutorSumaryDto> Put(Long id, AutorRequestDto autorRequest);

    ResponseEntity<Void> delete(Long id);
}
