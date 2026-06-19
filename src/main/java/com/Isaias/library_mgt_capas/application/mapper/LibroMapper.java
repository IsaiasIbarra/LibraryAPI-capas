package com.Isaias.library_mgt_capas.application.mapper;

import com.Isaias.library_mgt_capas.application.dto.libros.request.LibroRequestDto;
import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroResponseDto;
import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroSimpleDto;
import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroSmallDto;
import com.Isaias.library_mgt_capas.application.dto.libros.response.LibroSummaryDto;
import com.Isaias.library_mgt_capas.persistence.entity.Libro;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        uses = { AutorMapper.class }
)
public interface LibroMapper {

    // Hacia el Dto
    @Mapping(target = "prestamos", source = "prestamos")
    LibroResponseDto toResponseDto(Libro libro);

    LibroSimpleDto toSimpleDto(Libro libro);

    LibroSmallDto toSmallDto(Libro libro);

    LibroSummaryDto toSummaryDto(Libro libro);

    // Hacia la entidad
    Libro toEntity(LibroRequestDto libroRequest);

    void updateEntity(@MappingTarget Libro libro, LibroRequestDto libroRequest);
}
