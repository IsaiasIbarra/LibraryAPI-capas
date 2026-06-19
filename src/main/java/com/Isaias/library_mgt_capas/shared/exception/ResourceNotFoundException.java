package com.Isaias.library_mgt_capas.shared.exception;

import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ResourceNotFoundException extends RuntimeException {
    // Constructor principal (Recibe String)
    public ResourceNotFoundException(String resourceType, Object resourceId) {
        super(String.format("%s no encontrado con el ID: %s", resourceType, resourceId));
        log.error("{} no encontrado con el ID: {}", resourceType, resourceId);
    }
}
