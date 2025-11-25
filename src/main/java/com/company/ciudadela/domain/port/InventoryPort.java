package com.company.ciudadela.domain.port;

import com.company.ciudadela.domain.MaterialType;
import reactor.core.publisher.Mono;
import java.util.Map;

public interface InventoryPort {
    Mono<Map<MaterialType, Integer>> snapshot();
    Mono<Void> reserveIfSufficient(Map<MaterialType, Integer> requirements);
}
