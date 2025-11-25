package com.company.ciudadela.scheduler;

import com.company.ciudadela.domain.OrderStatus;
import com.company.ciudadela.domain.port.OrderRepositoryPort;
import com.company.ciudadela.domain.port.TxPort;
import java.time.LocalDate;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;

@Component
@RequiredArgsConstructor
public class OrderStatusScheduler {
  private static final Logger log = LoggerFactory.getLogger(OrderStatusScheduler.class);

  private final OrderRepositoryPort orderRepository;
  private final TxPort txPort;

  @Scheduled(cron = "${app.cron.morning:0 0 8 * * *}")
  public void morningProgressCheck() {
    var today = LocalDate.now();
    orderRepository
        .findByStartDate(today)
        .filter(o -> OrderStatus.PENDING.equals(o.getStatus()))
        .map(
            o -> {
              o.setStatus(OrderStatus.IN_PROGRESS);
              return o;
            })
        .collectList()
        .flatMapMany(list -> Flux.fromIterable(list).flatMap(orderRepository::save))
        .count()
        .transform(txPort::transactional)
        .subscribe(
            updated ->
                log.info(
                    "Morning job updated {} orders to IN_PROGRESS for date {}", updated, today),
            err -> log.error("Morning job failed", err));
  }

  @Scheduled(cron = "${app.cron.night:0 0 20 * * *}")
  public void nightCompletionCheck() {
    var today = LocalDate.now();
    orderRepository
        .findByEndDate(today)
        .filter(o -> OrderStatus.IN_PROGRESS.equals(o.getStatus()))
        .map(
            o -> {
              o.setStatus(OrderStatus.COMPLETED);
              return o;
            })
        .collectList()
        .flatMapMany(list -> Flux.fromIterable(list).flatMap(orderRepository::save))
        .count()
        .transform(txPort::transactional)
        .subscribe(
            updated ->
                log.info("Night job updated {} orders to COMPLETED for date {}", updated, today),
            err -> log.error("Night job failed", err));
  }
}
