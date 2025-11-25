package com.company.ciudadela.application;

import com.company.ciudadela.api.dto.OrderPendingDTO;
import com.company.ciudadela.api.dto.ReportResponse;
import com.company.ciudadela.domain.ConstructionType;
import com.company.ciudadela.domain.MaterialType;
import com.company.ciudadela.domain.OrderStatus;
import com.company.ciudadela.domain.model.Order;
import com.company.ciudadela.domain.port.InventoryPort;
import com.company.ciudadela.domain.port.OrderRepositoryPort;
import java.time.LocalDate;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

@Service
public class ReactiveConstructionService {

    private final OrderRepositoryPort orderPort;
    private final InventoryPort inventoryPort;
    private final com.company.ciudadela.domain.port.TxPort txPort;

    public ReactiveConstructionService(OrderRepositoryPort orderPort,
                                       InventoryPort inventoryPort,
                                       com.company.ciudadela.domain.port.TxPort txPort) {
        this.orderPort = orderPort;
        this.inventoryPort = inventoryPort;
        this.txPort = txPort;
    }

    public Mono<Order> createOrder(ConstructionType type, int x, int y, LocalDate requestedDate) {
        return orderPort.existsByCoord(x, y)
                .flatMap(exists -> exists ? Mono.<Order>error(new IllegalStateException("Coordinate already used")) : Mono.empty())
                .then(orderPort.findTopByEndDateDesc())
                .map(o -> Optional.ofNullable(o.getEndDate()))
                .defaultIfEmpty(Optional.empty())
                .flatMap(optLastEnd -> {
                    var lastEnd = optLastEnd.orElse(null);
                    var start = calculateStartDate(requestedDate, lastEnd);
                    var end = calculateEndDate(start, type.getDurationDays());
                    Map<MaterialType, Integer> requirements = new EnumMap<>(type.getRequirements());
                    return inventoryPort.reserveIfSufficient(requirements)
                            .then(Mono.defer(() -> {
                                var order = new Order();
                                order.setType(type.name());
                                order.setCoordX(x);
                                order.setCoordY(y);
                                order.setStatus(OrderStatus.PENDING);
                                order.setRequestedDate(requestedDate);
                                order.setStartDate(start);
                                order.setEndDate(end);
                                return orderPort.save(order);
                            }))
                            .transform(txPort::transactional);
                });
    }

    public Mono<LocalDate> getProjectEndDate() {
        return orderPort.findTopByEndDateDesc()
                .map(Order::getEndDate)
                ;
    }

    public Mono<ReportResponse> getReport() {
        Mono<List<Order>> pending = orderPort.findByStatus(OrderStatus.PENDING.name()).collectList();
        Mono<List<Order>> inProgress = orderPort.findByStatus(OrderStatus.IN_PROGRESS.name()).collectList();
        Mono<List<Order>> completed = orderPort.findByStatus(OrderStatus.COMPLETED.name()).collectList();
        return Mono.zip(pending, inProgress, completed)
                .map(tuple -> {
                    var pendingList = tuple.getT1();
                    var inProgressList = tuple.getT2();
                    var completedList = tuple.getT3();

                    Map<String, Long> inProgressByType = inProgressList.stream()
                            .collect(Collectors.groupingBy(Order::getType, Collectors.counting()));
                    Map<String, Long> completedByType = completedList.stream()
                            .collect(Collectors.groupingBy(Order::getType, Collectors.counting()));

                    var pendingCompact = pendingList.stream()
                            .map(o -> new OrderPendingDTO(
                                    o.getId(),
                                    o.getType(),
                                    o.getCoordX(),
                                    o.getCoordY(),
                                    o.getStartDate() == null ? "" : o.getStartDate().toString(),
                                    o.getEndDate() == null ? "" : o.getEndDate().toString()
                            ))
                            .toList();

                    return new ReportResponse(pendingCompact, inProgressByType, completedByType);
                });
    }

    private LocalDate calculateStartDate(LocalDate requestedDate, LocalDate lastEnd) {
        var base = requestedDate.plusDays(1);
        return Optional.ofNullable(lastEnd)
                .map(d -> d.plusDays(1))
                .filter(afterLast -> afterLast.isAfter(base))
                .orElse(base);
    }

    private LocalDate calculateEndDate(LocalDate start, int durationDays) {
        return start.plusDays(durationDays);
    }
}
