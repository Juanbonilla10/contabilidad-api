package com.contabilidad.backend.dto;

import lombok.Data;

@Data
public class CardRequestDTO {

    public Long userId;
    public String name;
    public String type;
    public  String bank;
}
