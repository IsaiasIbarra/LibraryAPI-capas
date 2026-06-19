package com.Isaias.library_mgt_capas.application.service.impl;

import com.Isaias.library_mgt_capas.application.dto.autores.request.AutorRequestDto;
import com.Isaias.library_mgt_capas.application.dto.autores.response.AutorResponseDto;
import com.Isaias.library_mgt_capas.application.dto.autores.response.AutorSimpleDto;
import com.Isaias.library_mgt_capas.application.dto.autores.response.AutorSumaryDto;
import com.Isaias.library_mgt_capas.application.mapper.AutorMapper;
import com.Isaias.library_mgt_capas.application.service.AutorService;
import com.Isaias.library_mgt_capas.persistence.entity.Autor;
import com.Isaias.library_mgt_capas.persistence.repository.AutorRepository;
import com.Isaias.library_mgt_capas.shared.exception.ResourceNotFoundException;
import java.util.List;
import java.util.function.Supplier;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static com.Isaias.library_mgt_capas.shared.constant.ResourceName.RESOURCE_AUTHOR;

@RequiredArgsConstructor
@Service
public class AutorServiceImpl implements AutorService {
    private final AutorRepository autorRepository;
    private final AutorMapper autorMapper;

    @Override
    public List<AutorSimpleDto> findAll() {
        List<Autor> autores = autorRepository.findAll();

        return autores.stream()
                      .map(autor -> autorMapper.toSimpleDto(autor))
                      .toList();
    }

    @Override
    public List<AutorResponseDto> findAllWithLibros() {
        List<Autor> autores = autorRepository.findAll();

        return autores.stream()
                      .map(autorMapper::toResponseDto)
                      .toList();
    }

    @Override
    public AutorResponseDto findById(Long id) {
        return autorRepository.findById(id)
                              .map(autorMapper::toResponseDto)
                              .orElseThrow(getResourceNotFoundExceptionSupplier(id));
    }


    @Override
    public AutorSumaryDto create(AutorRequestDto autorRequest) {
        Autor saveAutor = autorMapper.toEntity(autorRequest);
        Autor autor = autorRepository.save(saveAutor);
        AutorSumaryDto response;
        response = autorMapper.toSummaryDto(autor);
        return response;
    }

    @Override
    public AutorSumaryDto update(Long id, AutorRequestDto autorRequest) {
        Autor autor = autorRepository.findById(id)
                                     .orElseThrow(getResourceNotFoundExceptionSupplier(id));

        autorMapper.updateEntity(autor, autorRequest);

        Autor autorUpdate = autorRepository.save(autor);
        return autorMapper.toSummaryDto(autorUpdate);
    }

    @Override
    public void deleteById(Long id) {
        autorRepository.findById(id)
                       .orElseThrow(getResourceNotFoundExceptionSupplier(id));
        autorRepository.deleteById(id);
    }


    private static Supplier<ResourceNotFoundException> getResourceNotFoundExceptionSupplier(Long id) {
        return () -> new ResourceNotFoundException(RESOURCE_AUTHOR, id);
    }

}
