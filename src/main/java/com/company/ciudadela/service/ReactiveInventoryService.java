package com.company.ciudadela.service;

import com.company.ciudadela.domain.MaterialType;
import com.company.ciudadela.repository.reactive.InventoryReactiveRepository;
import java.util.EnumMap;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;
import com.company.ciudadela.domain.reactive.InventoryRow;

@Service
public class ReactiveInventoryService {

    private final InventoryReactiveRepository reactiveRepo;

    public ReactiveInventoryService(InventoryReactiveRepository reactiveRepo) {
        this.reactiveRepo = reactiveRepo;
    }

    public Mono<Map<MaterialType, Integer>> snapshot() {
        return reactiveRepo.findAll()
                .reduce(new EnumMap<MaterialType, Integer>(MaterialType.class), (acc, row) -> {
                    var material = MaterialType.valueOf(row.getMaterial());
                    acc.put(material, row.getQuantity() == null ? 0 : row.getQuantity());
                    return acc;
                });
    }

    public Mono<Void> reserveIfSufficient(Map<MaterialType, Integer> requirements, TransactionalOperator tx) {
        return reactiveRepo.findAll().collectMap(
                        r -> MaterialType.valueOf(r.getMaterial()),
                        r -> r
                )
                .flatMap(rowsByMat -> {
                    // validate
                    for (var e : requirements.entrySet()) {
                        var row = rowsByMat.get(e.getKey());
                        var available = row == null || row.getQuantity() == null ? 0 : row.getQuantity();
                        if (available < e.getValue()) {
                            return Mono.error(new IllegalStateException("Insufficient materials"));
                        }
                    }
                    // decrement
                    return Flux.fromIterable(requirements.entrySet())
                            .flatMap(e -> {
                                var row = rowsByMat.get(e.getKey());
                                row.setQuantity((row.getQuantity() == null ? 0 : row.getQuantity()) - e.getValue());
                                return reactiveRepo.save(row);
                            })
                            .then();
                })
                .as(tx::transactional);
    }

    public Mono<Void> seedIfEmpty(Map<MaterialType, Integer> init, TransactionalOperator tx) {
        return reactiveRepo.count()
                .flatMap(count -> {
                    if (count > 0) return Mono.empty();
                    return Flux.fromIterable(init.entrySet())
                            .map(e -> {
                                var row = new InventoryRow();
                                row.setMaterial(e.getKey().name());
                                row.setQuantity(e.getValue());
                                return row;
                            })
                            .as(reactiveRepo::saveAll)
                            .then();
                })
                .as(tx::transactional);
    }
}
