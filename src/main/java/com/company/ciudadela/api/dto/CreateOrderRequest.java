package com.company.ciudadela.api.dto;

import com.company.ciudadela.domain.ConstructionType;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateOrderRequest {
    @NotNull
    private ConstructionType type;

    @NotNull
    private Integer x;

    @NotNull
    private Integer y;

    private String requestedDate; // ISO yyyy-MM-dd, optional
}
