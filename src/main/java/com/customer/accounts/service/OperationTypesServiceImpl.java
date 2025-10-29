package com.customer.accounts.service;

import com.customer.accounts.model.OperationType;
import com.customer.accounts.repository.OperationTypesRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
public class OperationTypesServiceImpl implements OperationTypesService{

    private final OperationTypesRepository operationTypesRepository;

    public OperationTypesServiceImpl(OperationTypesRepository operationTypesRepository) {
        this.operationTypesRepository = operationTypesRepository;
    }

    @Override
    @Cacheable(value = "operationTypes", key = "#id")
    public OperationType getOperationTypeById(Long id) {
        return operationTypesRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("OperationType not found with ID: " + id));
    }
}
