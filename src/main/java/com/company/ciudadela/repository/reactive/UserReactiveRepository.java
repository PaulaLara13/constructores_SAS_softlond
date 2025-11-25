package com.company.ciudadela.repository.reactive;

import com.company.ciudadela.domain.reactive.UserAccountRow;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserReactiveRepository extends ReactiveCrudRepository<UserAccountRow, String> {
}
