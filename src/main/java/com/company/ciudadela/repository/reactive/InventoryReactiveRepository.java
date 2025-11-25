package com.company.ciudadela.repository.reactive;

import com.company.ciudadela.domain.reactive.InventoryRow;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InventoryReactiveRepository extends ReactiveCrudRepository<InventoryRow, String> {
}
