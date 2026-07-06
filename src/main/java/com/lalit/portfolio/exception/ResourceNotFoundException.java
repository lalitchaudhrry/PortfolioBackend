package com.lalit.portfolio.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String message) {
        super(message);
    }

    public static ResourceNotFoundException forSlug(String slug) {
        return new ResourceNotFoundException("Project not found with slug: " + slug);
    }

    public static ResourceNotFoundException forId(String id) {
        return new ResourceNotFoundException("Resource not found with id: " + id);
    }
}