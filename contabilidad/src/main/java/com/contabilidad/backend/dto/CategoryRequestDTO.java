package com.contabilidad.backend.dto;

import com.contabilidad.backend.model.TransactionType;

public class CategoryRequestDTO {
    public Long userId;
    public String name;
    public TransactionType transactionType;
}
