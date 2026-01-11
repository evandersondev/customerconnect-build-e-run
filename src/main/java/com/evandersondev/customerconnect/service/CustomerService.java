package com.evandersondev.customerconnect.service;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.evandersondev.customerconnect.controller.dto.CreateCustomerDto;
import com.evandersondev.customerconnect.controller.dto.UpdateCustomerDto;
import com.evandersondev.customerconnect.entity.CustomerEntity;
import com.evandersondev.customerconnect.repository.CustomerRepository;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public CustomerEntity createCustomer(CreateCustomerDto dto) {
        var entity = new CustomerEntity();
        entity.setFullName(dto.fullName());
        entity.setCpf(dto.cpf());
        entity.setEmail(dto.email());
        entity.setPhoneNumber(dto.phoneNumber());

        return this.customerRepository.save(entity);
    }

    public Page<CustomerEntity> findAll(Integer page, Integer pageSize, String orderBy, String cpf, String email) {
        PageRequest pageRequest = getPageRequest(page, pageSize, orderBy);

        return findWithFilter(cpf, email, pageRequest);
    }

    private Page<CustomerEntity> findWithFilter(String cpf, String email, PageRequest pageRequest) {
        if (StringUtils.hasText(cpf) && StringUtils.hasText(email)) {
            return this.customerRepository.findByCpfAndEmail(cpf, email, pageRequest);
        }

        if (StringUtils.hasText(cpf)) {
            return this.customerRepository.findByCpf(cpf, pageRequest);
        }

        if (StringUtils.hasText(email)) {
            return this.customerRepository.findByEmail(email, pageRequest);
        }

        return this.customerRepository.findAll(pageRequest);
    }

    private PageRequest getPageRequest(Integer page, Integer pageSize, String orderBy) {
        var direction = Sort.Direction.DESC;
        if (orderBy.equals("asc")) {
            direction = Sort.Direction.ASC;
        }

        return PageRequest.of(page, pageSize, direction, "createdAt");
    }

    public Optional<CustomerEntity> findById(Long customerId) {
        return this.customerRepository.findById(customerId);
    }

    public Optional<CustomerEntity> updateById(Long customerId, UpdateCustomerDto dto) {
        var customer = this.customerRepository.findById(customerId);

        if (customer.isPresent()) {
            updateFields(dto, customer);

            this.customerRepository.save(customer.get());
        }

        return customer;
    }

    private void updateFields(UpdateCustomerDto dto, Optional<CustomerEntity> customer) {
        if (StringUtils.hasText(dto.fullName())) {
            customer.get().setFullName(dto.fullName());
        }

        if (StringUtils.hasText(dto.email())) {
            customer.get().setEmail(dto.email());
        }

        if (StringUtils.hasText(dto.phoneNumber())) {
            customer.get().setPhoneNumber(dto.phoneNumber());
        }
    }

    public boolean deleteById(Long customerId) {
        var exists = this.customerRepository.existsById(customerId);

        if (exists) {
            this.customerRepository.deleteById(customerId);
        }

        return exists;
    }

}
