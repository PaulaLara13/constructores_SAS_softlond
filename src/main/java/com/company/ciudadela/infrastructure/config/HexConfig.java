package com.company.ciudadela.infrastructure.config;

import com.company.ciudadela.domain.port.InventoryPort;
import com.company.ciudadela.domain.port.OrderRepositoryPort;
import com.company.ciudadela.domain.port.TxPort;
import com.company.ciudadela.infrastructure.adapter.InventoryReactiveAdapter;
import com.company.ciudadela.infrastructure.adapter.OrderRepositoryReactiveAdapter;
import com.company.ciudadela.infrastructure.adapter.TxReactiveAdapter;
import com.company.ciudadela.repository.reactive.ReactiveConstructionOrderRepository;
import com.company.ciudadela.service.ReactiveInventoryService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.reactive.TransactionalOperator;

@Configuration
public class HexConfig {

    @Bean
    public OrderRepositoryPort orderRepositoryPort(ReactiveConstructionOrderRepository repo) {
        return new OrderRepositoryReactiveAdapter(repo);
    }

    @Bean
    public InventoryPort inventoryPort(ReactiveInventoryService inventoryService, TransactionalOperator tx) {
        return new InventoryReactiveAdapter(inventoryService, tx);
    }

    @Bean
    public TxPort txPort(TransactionalOperator tx) {
        return new TxReactiveAdapter(tx);
    }
}
