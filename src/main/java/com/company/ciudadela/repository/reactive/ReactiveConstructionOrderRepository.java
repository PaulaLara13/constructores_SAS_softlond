package com.company.ciudadela.repository.reactive;

import com.company.ciudadela.domain.reactive.ConstructionOrderRow;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface ReactiveConstructionOrderRepository extends ReactiveCrudRepository<ConstructionOrderRow, Long> {
    Mono<Boolean> existsByCoordXAndCoordY(Integer coordX, Integer coordY);
    Mono<ConstructionOrderRow> findTopByOrderByEndDateDesc();
    Flux<ConstructionOrderRow> findByStatus(String status);
    Flux<ConstructionOrderRow> findByStartDate(java.time.LocalDate startDate);
    Flux<ConstructionOrderRow> findByEndDate(java.time.LocalDate endDate);
}
