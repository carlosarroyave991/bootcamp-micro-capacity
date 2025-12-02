package com.bootcamp.micro.capacity.infraestructure.adapters.webclient;

import com.bootcamp.micro.capacity.domain.exception.ValidationException;
import com.bootcamp.micro.capacity.domain.model.TechnologyModel;
import com.bootcamp.micro.capacity.domain.ports.spi.TechnologyPersistencePort;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.resp.TechnologyResponse;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.mapper.TechnologyDtoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.Map;

import static com.bootcamp.micro.capacity.domain.exception.error.CommonErrorCode.INVALID_ID;

@Component
@RequiredArgsConstructor
public class TechnologyServiceAdapter implements TechnologyPersistencePort {
    
    private final WebClient webClient;
    private final TechnologyDtoMapper mapper;
    
    @Value("${technology.service.url}")
    private String technologyServiceUrl;

    @Override
    public Mono<Void> associateTechnologiesToCapacity(Long capacityId, List<Long> technologyIds) {
        Map<String, Object> requestBody = Map.of(
                "capacityId", capacityId,
                "technologyIds", technologyIds
        );
        
        return webClient.post()
                .uri("/api/technologies/associate")
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(Void.class)
                .onErrorMap(WebClientResponseException.class, this::mapWebClientError);
    }

    @Override
    public Flux<TechnologyModel> getTechnologiesByCapacity(Long capacityId) {
        return webClient.get()
                .uri("/api/technologies/capacity/{capacityId}", capacityId)
                .retrieve()
                .bodyToFlux(TechnologyResponse.class)
                .map(mapper::toModel)
                .onErrorMap(WebClientResponseException.class, this::mapWebClientError);
    }

    // Método para llamar al endpoint /api/capacities del microservicio Technology
    public Flux<Object> getCapacitiesFromTechnologyService() {
        return webClient.get()
                .uri("/api/capacities")
                .retrieve()
                .bodyToFlux(Object.class)
                .onErrorMap(WebClientResponseException.class, this::mapWebClientError);
    }


    
    private Throwable mapWebClientError(WebClientResponseException ex) {
        if (ex.getStatusCode() == HttpStatus.BAD_REQUEST) {
            // El microservicio technology devolvió 400 - Invalid identifier
            return new ValidationException(INVALID_ID);
        }
        // Para otros errores, mantener el original
        return ex;
    }
}