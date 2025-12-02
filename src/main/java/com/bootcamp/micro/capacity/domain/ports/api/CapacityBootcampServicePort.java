package com.bootcamp.micro.capacity.domain.ports.api;

import com.bootcamp.micro.capacity.domain.model.BootcampWithCapacitiesModel;
import com.bootcamp.micro.capacity.domain.model.CapacityModel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

public interface CapacityBootcampServicePort {
    Mono<Void> associateCapacitiesToBootcamp(Long bootcampId, List<Long> capacityIds);
    Flux<CapacityModel> getCapacitiesByBootcamp(Long bootcampId);
    Flux<BootcampWithCapacitiesModel> getAllCapacitiesWithTechnologies();
}
