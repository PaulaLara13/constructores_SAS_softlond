package com.company.ciudadela.infrastructure.adapter;

import com.company.ciudadela.domain.MaterialType;
import com.company.ciudadela.domain.port.InventoryPort;
import com.company.ciudadela.service.ReactiveInventoryService;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Mono;

import java.util.Map;

public class InventoryReactiveAdapter implements InventoryPort {

    private final ReactiveInventoryService inventoryService;
    private final TransactionalOperator tx;

    public InventoryReactiveAdapter(ReactiveInventoryService inventoryService, TransactionalOperator tx) {
        this.inventoryService = inventoryService;
        this.tx = tx;
    }

    @Override
    public Mono<Map<MaterialType, Integer>> snapshot() {
        return inventoryService.snapshot();
    }

    @Override
    public Mono<Void> reserveIfSufficient(Map<MaterialType, Integer> requirements) {
        return inventoryService.reserveIfSufficient(requirements, tx);
    }
}
