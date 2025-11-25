package com.company.ciudadela.domain.port;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface TxPort {
    <T> Mono<T> transactional(Mono<T> mono);
    <T> Flux<T> transactional(Flux<T> flux);
    Mono<Void> transactionalVoid(Mono<Void> mono);
}
