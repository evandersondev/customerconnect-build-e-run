package com.evandersondev.customerconnect.controller.dto;

public record PaginationResponse(
        Integer page,
        Integer size,
        Long totalElements,
        Integer totalPages) {
}
