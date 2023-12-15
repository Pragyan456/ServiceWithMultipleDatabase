package org.example.api;

import org.example.model.YourEntity;
import org.example.model.YourEntityRequest;
import org.example.service.YourEntityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/entities")
public class YourEntityController {

    @Autowired
    private YourEntityService service;

    @GetMapping
    public Flux<YourEntity> getAllEntities() {
        return service.getAllEntities();
    }

    @PostMapping
    public Mono<YourEntity> createEntity(@RequestBody YourEntityRequest request) {
        return service.createEntity(request);
    }
}