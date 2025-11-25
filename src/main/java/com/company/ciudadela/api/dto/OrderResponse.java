package com.company.ciudadela.api.dto;

public record OrderResponse(
        Long id,
        String type,
        int x,
        int y,
        String requestedDate,
        String startDate,
        String endDate,
        String status
) {}
