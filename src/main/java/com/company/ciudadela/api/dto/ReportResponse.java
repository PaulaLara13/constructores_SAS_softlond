package com.company.ciudadela.api.dto;

import java.util.List;
import java.util.Map;

public record ReportResponse(
        List<OrderPendingDTO> pending,
        Map<String, Long> inProgressByType,
        Map<String, Long> completedByType
) {}
