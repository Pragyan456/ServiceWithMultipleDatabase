package org.example.repository;

import org.example.model.YourEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface YourEntityRepository extends ReactiveCrudRepository<YourEntity, Long> {
}