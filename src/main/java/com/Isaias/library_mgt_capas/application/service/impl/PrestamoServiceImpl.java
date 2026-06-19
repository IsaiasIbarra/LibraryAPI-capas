package com.Isaias.library_mgt_capas.application.service.impl;

import com.Isaias.library_mgt_capas.application.dto.prestamos.request.PrestamoRequestDto;
import com.Isaias.library_mgt_capas.application.dto.prestamos.response.PrestamoResponseDto;
import com.Isaias.library_mgt_capas.application.dto.prestamos.response.PrestamoSimpleDto;
import com.Isaias.library_mgt_capas.application.dto.prestamos.response.PrestamoSummaryDto;
import com.Isaias.library_mgt_capas.application.mapper.PrestamoMapper;
import com.Isaias.library_mgt_capas.application.service.PrestamoService;
import com.Isaias.library_mgt_capas.persistence.entity.Prestamo;
import com.Isaias.library_mgt_capas.persistence.repository.PrestamoRepository;
import com.Isaias.library_mgt_capas.shared.exception.ResourceNotFoundException;
import java.util.List;
import java.util.function.Supplier;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import static com.Isaias.library_mgt_capas.shared.constant.ResourceName.RESOURCE_LOAN;

@RequiredArgsConstructor
@Service
public class PrestamoServiceImpl implements PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final PrestamoMapper prestamoMapper;

    @Override
    public List<PrestamoSummaryDto> findAll() {
        return prestamoRepository.findAll()
                                 .stream()
                                 .map(prestamoMapper::toSummaryDto)
                                 .toList();
    }

    @Override
    public List<PrestamoResponseDto> findAllByLibroId(Long libroId) {
        return prestamoRepository.findAllByLibroId(libroId)
                                 .stream()
                                 .map(prestamoMapper::toResponseDto)
                                 .toList();
    }

    @Override
    public PrestamoSimpleDto findById(Long id) {
        return prestamoRepository.findById(id)
                                 .map(prestamoMapper::toSimpleDto)
                                 .orElseThrow(getResourceNotFoundExceptionSupplier(id));
    }

    @Override
    public PrestamoSummaryDto create(PrestamoRequestDto prestamoRequest) {
        Prestamo prestamo = prestamoRepository.save(prestamoMapper.toEntity(prestamoRequest));
        return prestamoMapper.toSummaryDto(prestamo);
    }

    @Override
    public PrestamoSummaryDto update(Long id, PrestamoRequestDto prestamoRequest) {
        Prestamo prestamo = prestamoRepository.findById(id)
                                              .orElseThrow(getResourceNotFoundExceptionSupplier(id));
        prestamoMapper.updateEntity(prestamo, prestamoRequest);
        Prestamo updatePrestamo = prestamoRepository.save(prestamo);
        return prestamoMapper.toSummaryDto(updatePrestamo);
    }

    @Override
    public void deleteById(Long id) {
        Prestamo prestamo = prestamoRepository.findById(id)
                                              .orElseThrow(getResourceNotFoundExceptionSupplier(id));
        prestamoRepository.delete(prestamo);
    }

    private static Supplier<ResourceNotFoundException> getResourceNotFoundExceptionSupplier(Long id) {
        return () -> new ResourceNotFoundException(RESOURCE_LOAN, id);
    }

}
