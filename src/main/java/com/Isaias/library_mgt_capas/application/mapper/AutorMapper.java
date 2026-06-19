package com.Isaias.library_mgt_capas.application.mapper;

import com.Isaias.library_mgt_capas.application.dto.autores.request.AutorRequestDto;
import com.Isaias.library_mgt_capas.application.dto.autores.response.AutorResponseDto;
import com.Isaias.library_mgt_capas.application.dto.autores.response.AutorSimpleDto;
import com.Isaias.library_mgt_capas.application.dto.autores.response.AutorSmallDto;
import com.Isaias.library_mgt_capas.application.dto.autores.response.AutorSumaryDto;
import com.Isaias.library_mgt_capas.persistence.entity.Autor;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING
)
public interface AutorMapper {

    // Hacia el Dtos
    @Mapping(target = "libros", source = "libros")
    AutorResponseDto toResponseDto(Autor autor);

    AutorSimpleDto toSimpleDto(Autor autor);

    AutorSmallDto toSmallDto(Autor autor);

    AutorSumaryDto toSummaryDto(Autor autor);

    // Hacia la entidad
    Autor toEntity(AutorRequestDto autorRequest);

    void updateEntity(@MappingTarget Autor autor, AutorRequestDto autorRequest);

}