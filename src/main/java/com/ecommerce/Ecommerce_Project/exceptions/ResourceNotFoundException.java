package com.ecommerce.Ecommerce_Project.exceptions;

public class ResourceNotFoundException extends RuntimeException {
    String resourceName;
    String field;
    String fieldName;
    Long fieldId;

    public ResourceNotFoundException(String message) {
        super(message);
    }

//    public ResourceNotFoundException() {
//    }
}
