package com.evandersondev.customerconnect.controller;

import java.net.URI;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.evandersondev.customerconnect.controller.dto.ApiResponse;
import com.evandersondev.customerconnect.controller.dto.CreateCustomerDto;
import com.evandersondev.customerconnect.controller.dto.PaginationResponse;
import com.evandersondev.customerconnect.controller.dto.UpdateCustomerDto;
import com.evandersondev.customerconnect.entity.CustomerEntity;
import com.evandersondev.customerconnect.service.CustomerService;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity<Void> createCustomer(@RequestBody CreateCustomerDto dto) {
        var customer = this.customerService.createCustomer(dto);
        return ResponseEntity.created(URI.create("/customers/" + customer.getCustomerId())).build();
    }

    @GetMapping
    public ResponseEntity<ApiResponse<CustomerEntity>> findAll(
            @RequestParam(value = "page", defaultValue = "0") Integer page,
            @RequestParam(value = "pageSize", defaultValue = "10") Integer pageSize,
            @RequestParam(value = "orderBy", defaultValue = "desc") String orderBy,
            @RequestParam(value = "cpf", required = false) String cpf,
            @RequestParam(value = "email", required = false) String email) {

        var pageResponse = this.customerService.findAll(page, pageSize, orderBy, cpf, email);
        return ResponseEntity.ok(new ApiResponse<>(
                pageResponse.getContent(),
                new PaginationResponse(
                        pageResponse.getNumber(),
                        pageResponse.getSize(),
                        pageResponse.getTotalElements(),
                        pageResponse.getTotalPages())));
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerEntity> findById(@PathVariable Long customerId) {
        var customer = this.customerService.findById(customerId);

        return customer.isPresent()
                ? ResponseEntity.ok(customer.get())
                : ResponseEntity.notFound().build();
    }

    @PutMapping("/{customerId}")
    public ResponseEntity<CustomerEntity> updateById(@PathVariable Long customerId,
            @RequestBody UpdateCustomerDto dto) {
        var customer = this.customerService.updateById(customerId, dto);

        return customer.isPresent()
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<CustomerEntity> deleteById(@PathVariable Long customerId) {
        var customerDeleted = this.customerService.deleteById(customerId);

        return customerDeleted
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

}
