package com.company.ciudadela.api.dto;

public record OrderPendingDTO(
        Long id,
        String type,
        int x,
        int y,
        String startDate,
        String endDate
) {}
