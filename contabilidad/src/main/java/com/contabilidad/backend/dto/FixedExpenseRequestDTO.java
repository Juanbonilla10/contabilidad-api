package com.contabilidad.backend.dto;

import java.math.BigDecimal;

public class FixedExpenseRequestDTO {
    public String userId;
    public String categoryId;
    public String cardId;
    public String name;
    public BigDecimal amount;
    public Boolean active;
}
