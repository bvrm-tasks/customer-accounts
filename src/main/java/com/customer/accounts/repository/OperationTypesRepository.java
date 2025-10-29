package com.customer.accounts.repository;

import com.customer.accounts.model.OperationType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OperationTypesRepository extends JpaRepository<OperationType, Long> {

}
