package com.company.ciudadela.infrastructure.adapter;

import com.company.ciudadela.domain.port.TxPort;
import org.springframework.transaction.reactive.TransactionalOperator;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public class TxReactiveAdapter implements TxPort {

    private final TransactionalOperator tx;

    public TxReactiveAdapter(TransactionalOperator tx) {
        this.tx = tx;
    }

    @Override
    public <T> Mono<T> transactional(Mono<T> mono) {
        return mono.as(tx::transactional);
    }

    @Override
    public <T> Flux<T> transactional(Flux<T> flux) {
        return flux.as(tx::transactional);
    }

    @Override
    public Mono<Void> transactionalVoid(Mono<Void> mono) {
        return mono.as(tx::transactional);
    }
}
