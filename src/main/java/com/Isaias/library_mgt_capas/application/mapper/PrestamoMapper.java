package com.Isaias.library_mgt_capas.application.mapper;


import com.Isaias.library_mgt_capas.application.dto.prestamos.request.PrestamoRequestDto;
import com.Isaias.library_mgt_capas.application.dto.prestamos.response.PrestamoResponseDto;
import com.Isaias.library_mgt_capas.application.dto.prestamos.response.PrestamoSimpleDto;
import com.Isaias.library_mgt_capas.application.dto.prestamos.response.PrestamoSmallDto;
import com.Isaias.library_mgt_capas.application.dto.prestamos.response.PrestamoSummaryDto;
import com.Isaias.library_mgt_capas.persistence.entity.Prestamo;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.MappingTarget;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        uses = { LibroMapper.class }
)
public interface PrestamoMapper {

    // Hacia el Dto
    // 🟢 SOLUCIÓN: Mapeo explícito del objeto origen al destino
    @Mapping(target = "libro", source = "libro")
    PrestamoResponseDto toResponseDto(Prestamo prestamo);

    PrestamoSimpleDto toSimpleDto(Prestamo Prestamo);

    PrestamoSmallDto toSmallDto(Prestamo Prestamo);

    PrestamoSummaryDto toSummaryDto(Prestamo Prestamo);

    // Hacia la entidad
    Prestamo toEntity(PrestamoRequestDto PrestamoRequest);

    void updateEntity(@MappingTarget Prestamo Prestamo, PrestamoRequestDto PrestamoRequest);

}
