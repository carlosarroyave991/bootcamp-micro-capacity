package com.bootcamp.micro.capacity.domain.ports.api;

import com.bootcamp.micro.capacity.domain.model.CapacityModel;
import com.bootcamp.micro.capacity.domain.model.CapacityWithTechnologiesModel;
import com.bootcamp.micro.capacity.domain.model.PagedCapacitiesModel;
import com.bootcamp.micro.capacity.domain.model.TechnologyModel;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.List;

public interface CapacityServicePort {
    Mono<CapacityModel> registerCapacity(CapacityModel model);
    Mono<Void> associateTechnologies(Long capacityId, List<Long> technologyIds);
    Flux<TechnologyModel> getTechnologiesByCapacity(Long capacityId);
    Mono<PagedCapacitiesModel> getCapacitiesWithTechnologies(int page, int size, String sortBy, String sortDir);
}
