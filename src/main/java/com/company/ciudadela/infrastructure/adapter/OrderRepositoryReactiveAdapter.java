package com.company.ciudadela.infrastructure.adapter;

import com.company.ciudadela.domain.model.Order;
import com.company.ciudadela.domain.port.OrderRepositoryPort;
import com.company.ciudadela.infrastructure.mapper.OrderMapper;
import com.company.ciudadela.repository.reactive.ReactiveConstructionOrderRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

public class OrderRepositoryReactiveAdapter implements OrderRepositoryPort {

    private final ReactiveConstructionOrderRepository repo;

    public OrderRepositoryReactiveAdapter(ReactiveConstructionOrderRepository repo) {
        this.repo = repo;
    }

    @Override
    public Mono<Boolean> existsByCoord(int x, int y) {
        return repo.existsByCoordXAndCoordY(x, y);
    }

    @Override
    public Mono<Order> findTopByEndDateDesc() {
        return repo.findTopByOrderByEndDateDesc().map(OrderMapper::toDomain);
    }

    @Override
    public Flux<Order> findByStatus(String status) {
        return repo.findByStatus(status).map(OrderMapper::toDomain);
    }

    @Override
    public Flux<Order> findByStartDate(LocalDate startDate) {
        return repo.findByStartDate(startDate).map(OrderMapper::toDomain);
    }

    @Override
    public Flux<Order> findByEndDate(LocalDate endDate) {
        return repo.findByEndDate(endDate).map(OrderMapper::toDomain);
    }

    @Override
    public Mono<Order> save(Order order) {
        return repo.save(OrderMapper.toRow(order)).map(OrderMapper::toDomain);
    }
}
