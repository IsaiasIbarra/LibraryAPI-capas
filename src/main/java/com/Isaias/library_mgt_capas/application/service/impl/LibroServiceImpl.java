package com.Isaias.library_mgt_capas.application.service.impl;

import com.Isaias.library_mgt_capas.application.dto.libros.request.LibroRequestDto;
import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroResponseDto;
import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroSimpleDto;
import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroSummaryDto;
import com.Isaias.library_mgt_capas.application.mapper.LibroMapper;
import com.Isaias.library_mgt_capas.application.service.LibroService;
import com.Isaias.library_mgt_capas.persistence.entity.Libro;
import com.Isaias.library_mgt_capas.persistence.repository.LibroRepository;
import com.Isaias.library_mgt_capas.shared.exception.ResourceNotFoundException;
import java.util.List;
import java.util.function.Supplier;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static com.Isaias.library_mgt_capas.shared.constant.ResourceName.RESOURCE_BOOK;

@RequiredArgsConstructor

@Service
public class LibroServiceImpl implements LibroService {

    private final LibroRepository libroRepository;
    private final LibroMapper libroMapper;

    @Override
    public List<LibroSummaryDto> findAll() {
        return libroRepository.findAll()
                              .stream()
                              .map(libroMapper::toSummaryDto)
                              .toList();
    }

    @Override
    public List<LibroResponseDto> findAllWithPrestamos() {
        List<Libro> libros = libroRepository.findAll();
        return libros.stream()
                     .map(libroMapper::toResponseDto)
                     .toList();
    }

    @Override
    public List<LibroSimpleDto> findAllByAutorId(Long autorId) {
        return libroRepository.findAllByAutorId(autorId)
                              .stream()
                              .map(libroMapper::toSimpleDto)
                              .toList();
    }

    @Override
    public LibroSimpleDto findById(Long id) {
        return libroRepository.findById(id)
                              .map(libroMapper::toSimpleDto)
                              .orElseThrow(getResourceNotFoundExceptionSupplier(id));
    }

    @Override
    public LibroSummaryDto create(LibroRequestDto libroRequest) {
        Libro libro = libroMapper.toEntity(libroRequest);
        Libro saveLibro = libroRepository.save(libro);
        return libroMapper.toSummaryDto(saveLibro);
    }

    @Override
    public LibroSummaryDto update(Long id, LibroRequestDto libroRequest) {
        Libro libro = libroRepository.findById(id)
                                     .orElseThrow(getResourceNotFoundExceptionSupplier(id));
        libroMapper.updateEntity(libro, libroRequest);
        Libro updateLibro = libroRepository.save(libro);
        return libroMapper.toSummaryDto(updateLibro);
    }

    @Override
    public void deleteById(Long id) {
        Libro libro = libroRepository.findById(id)
                                     .orElseThrow(getResourceNotFoundExceptionSupplier(id));
        libroRepository.delete(libro);
    }

    private static Supplier<ResourceNotFoundException> getResourceNotFoundExceptionSupplier(Long id) {
        return () -> new ResourceNotFoundException(RESOURCE_BOOK, id);
    }
}
