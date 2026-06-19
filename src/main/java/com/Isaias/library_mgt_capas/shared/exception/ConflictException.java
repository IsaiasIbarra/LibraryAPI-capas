package com.Isaias.library_mgt_capas.shared.exception;

public class ConflictException extends RuntimeException{
    public ConflictException(String resourceType, String field, String value) {

        super(String.format("%s con el  %s '%s' ya existe", resourceType, field, value));
    }
}
