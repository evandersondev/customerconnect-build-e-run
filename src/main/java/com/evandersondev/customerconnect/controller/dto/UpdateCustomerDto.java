package com.evandersondev.customerconnect.controller.dto;

public record UpdateCustomerDto(
        String fullName,
        String email,
        String phoneNumber) {
}
