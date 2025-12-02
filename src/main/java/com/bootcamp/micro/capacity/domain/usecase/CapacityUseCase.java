package com.bootcamp.micro.capacity.domain.usecase;

import com.bootcamp.micro.capacity.domain.exception.DuplicateResourceException;
import com.bootcamp.micro.capacity.domain.exception.ValidationException;
import com.bootcamp.micro.capacity.domain.model.*;
import com.bootcamp.micro.capacity.domain.ports.api.CapacityServicePort;
import com.bootcamp.micro.capacity.domain.ports.spi.CapacityPersistencePort;
import com.bootcamp.micro.capacity.domain.ports.spi.TechnologyPersistencePort;
import lombok.RequiredArgsConstructor;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.Comparator;
import java.util.HashSet;
import java.util.List;

import static com.bootcamp.micro.capacity.domain.exception.error.CommonErrorCode.*;

@RequiredArgsConstructor
public class CapacityUseCase implements CapacityServicePort {
    private final CapacityPersistencePort persistencePort;
    private final TechnologyPersistencePort technologyPersistence;

    @Override
    @Transactional
    public Mono<CapacityModel> registerCapacity(CapacityModel model) {
        return persistencePort.findByName(model.getName())
                .flatMap(existingCapacity ->
                        Mono.<CapacityModel>error(new DuplicateResourceException(RESOURCE_ALREADY_EXISTS))
                )
                .switchIfEmpty(Mono.defer(() -> persistencePort.save(model)));
    }

    @Override
    public Mono<Void> associateTechnologies(Long capacityId, List<Long> technologyIds) {
        return validateTechnologyAssociation(technologyIds)
                .then(persistencePort.existsById(capacityId)
                        .filter(exists -> exists)
                        .switchIfEmpty(Mono.error(new DuplicateResourceException(RESOURCE_NOT_FOUND)))
                        .then(technologyPersistence.associateTechnologiesToCapacity(capacityId, technologyIds)));
    }

    @Override
    public Flux<TechnologyModel> getTechnologiesByCapacity(Long capacityId) {
        return technologyPersistence.getTechnologiesByCapacity(capacityId);
    }



    @Override
    public Mono<PagedCapacitiesModel> getCapacitiesWithTechnologies(int page, int size, String sortBy, String sortDir) {
        return Mono.zip(
                persistencePort.findAllPaged(page, size, sortBy, sortDir).collectList(),
                persistencePort.count()
        ).flatMap(tuple -> {
            List<CapacityModel> capacities = tuple.getT1();
            long totalElements = tuple.getT2();
            
            return Flux.fromIterable(capacities)
                    .flatMap(capacity -> 
                            technologyPersistence.getTechnologiesByCapacity(capacity.getId())
                                    .map(tech -> new TechnologySummaryModel(tech.getId(), tech.getName()))
                                    .collectList()
                                    .onErrorReturn(List.of())
                                    .map(technologies -> new CapacityWithTechnologiesModel(
                                            capacity.getId(),
                                            capacity.getName(),
                                            technologies
                                    ))
                    )
                    .collectList()
                    .map(content -> {
                        // Ordenamiento
                        if ("name".equals(sortBy)) {
                            content.sort("desc".equals(sortDir) ? 
                                Comparator.comparing(CapacityWithTechnologiesModel::getName, Comparator.nullsLast(Comparator.naturalOrder())).reversed() :
                                Comparator.comparing(CapacityWithTechnologiesModel::getName, Comparator.nullsLast(Comparator.naturalOrder())));
                        } else if ("technologyCount".equals(sortBy)) {
                            content.sort("desc".equals(sortDir) ?
                                Comparator.comparing((CapacityWithTechnologiesModel c) -> c.getTechnologies().size()).reversed() :
                                Comparator.comparing((CapacityWithTechnologiesModel c) -> c.getTechnologies().size()));
                        }
                        
                        int totalPages = (int) Math.ceil((double) totalElements / size);
                        return new PagedCapacitiesModel(
                                content,
                                page,
                                size,
                                totalElements,
                                totalPages,
                                page == 0,
                                page >= totalPages - 1
                        );
                    });
        });
    }



    private Mono<Void> validateTechnologyAssociation(List<Long> technologyIds) {
        if (technologyIds.size() < 3) {
            return Mono.error(new ValidationException(INSUFFICIENT_TECHNOLOGIES));
        }
        if (technologyIds.size() > 20) {
            return Mono.error(new ValidationException(EXCESSIVE_TECHNOLOGIES));
        }
        if (new HashSet<>(technologyIds).size() != technologyIds.size()) {
            return Mono.error(new ValidationException(DUPLICATE_TECHNOLOGIES));
        }
        return Mono.empty();
    }
}