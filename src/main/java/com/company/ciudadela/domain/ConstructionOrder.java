package com.company.ciudadela.domain;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ConstructionOrder {
    private Long id;

    private ConstructionType type;

    private Coordinate coordinate;

    private OrderStatus status;

    private LocalDate requestedDate;
    private LocalDate startDate;
    private LocalDate endDate;
}
