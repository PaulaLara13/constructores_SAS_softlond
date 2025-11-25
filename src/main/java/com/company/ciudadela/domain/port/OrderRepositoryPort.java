package com.company.ciudadela.domain.port;

import com.company.ciudadela.domain.model.Order;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.time.LocalDate;

public interface OrderRepositoryPort {
    Mono<Boolean> existsByCoord(int x, int y);
    Mono<Order> findTopByEndDateDesc();
    Flux<Order> findByStatus(String status);
    Flux<Order> findByStartDate(LocalDate startDate);
    Flux<Order> findByEndDate(LocalDate endDate);
    Mono<Order> save(Order order);
}
