package com.company.ciudadela.api;

import com.company.ciudadela.api.dto.CreateOrderRequest;
import com.company.ciudadela.api.dto.OrderResponse;
import com.company.ciudadela.api.dto.ProjectEndDateResponse;
import com.company.ciudadela.api.dto.ReportResponse;
import com.company.ciudadela.domain.MaterialType;
import com.company.ciudadela.service.ReactiveInventoryService;
import com.company.ciudadela.application.ReactiveConstructionService;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class ConstructionController {

    private final ReactiveConstructionService reactiveConstructionService;
    private final ReactiveInventoryService reactiveInventoryService;

    public ConstructionController(ReactiveConstructionService reactiveConstructionService,
                                  ReactiveInventoryService reactiveInventoryService) {
        this.reactiveConstructionService = reactiveConstructionService;
        this.reactiveInventoryService = reactiveInventoryService;
    }

    @PostMapping("/orders")
    public Mono<ResponseEntity<OrderResponse>> createOrder(@Valid @RequestBody CreateOrderRequest req) {
        var date = (req.getRequestedDate() == null || req.getRequestedDate().isBlank())
                ? LocalDate.now() : LocalDate.parse(req.getRequestedDate());
        return reactiveConstructionService.createOrder(req.getType(), req.getX(), req.getY(), date)
                .map(created -> new OrderResponse(
                        created.getId(),
                        created.getType(),
                        created.getCoordX() == null ? 0 : created.getCoordX(),
                        created.getCoordY() == null ? 0 : created.getCoordY(),
                        created.getRequestedDate() == null ? "" : created.getRequestedDate().toString(),
                        created.getStartDate() == null ? "" : created.getStartDate().toString(),
                        created.getEndDate() == null ? "" : created.getEndDate().toString(),
                        created.getStatus() == null ? "" : created.getStatus().name()
                ))
                .map(resp -> ResponseEntity.status(HttpStatus.CREATED).body(resp));
    }

    @GetMapping("/orders/end-date")
    public Mono<ResponseEntity<ProjectEndDateResponse>> getEndDate() {
        return reactiveConstructionService.getProjectEndDate()
                .map(end -> ResponseEntity.ok(new ProjectEndDateResponse(end == null ? "" : end.toString())));
    }

    @GetMapping("/inventory")
    public Mono<ResponseEntity<Map<MaterialType, Integer>>> inventory() {
        return reactiveInventoryService.snapshot().map(ResponseEntity::ok);
    }

    @GetMapping("/orders/report")
    public Mono<ResponseEntity<ReportResponse>> report() {
        return reactiveConstructionService.getReport()
                .map(ResponseEntity::ok);
    }
}
