package com.contabilidad.backend.dto;

import com.contabilidad.backend.model.TransactionType;

import java.math.BigDecimal;

public class TransactionRequestDTO {
    public Long userId;
    public Long cardId;
    public Long categoryId;
    public Long fixedExpenseId;
    public TransactionType transactionType;
    public BigDecimal amount;
    public String description;

}
