package com.customer.accounts.model;

import jakarta.persistence.*;

@Entity
@Table(name = "operation_types")
public class OperationType {

    @Id
    @Column(name = "operation_type_id")
    private Long operationTypeId;

    @Column(name = "description", nullable = false)
    private String description;

    public OperationType() {
    }

    public OperationType(Long operationTypeId, String description) {
        this.operationTypeId = operationTypeId;
        this.description = description;
    }

    public Long getOperationTypeId() {
        return operationTypeId;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "OperationType{" +
                "operationTypeId=" + operationTypeId +
                ", description='" + description + '\'' +
                '}';
    }
}

