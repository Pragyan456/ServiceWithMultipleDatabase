package org.example.service;

import org.example.mapper.YourEntityMapper;
import org.example.model.YourEntity;
import org.example.model.YourEntityRequest;
import org.example.repository.YourEntityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class YourEntityService {

    @Autowired
    private YourEntityRepository repository;

    @Autowired
    private YourEntityMapper mapper;

    public Flux<YourEntity> getAllEntities() {
        return repository.findAll();
    }

    public Mono<YourEntity> createEntity(YourEntityRequest request) {
        YourEntity entity = mapper.toEntity(request);
        return repository.save(entity);
    }
}