package com.bootcamp.micro.capacity.infraestructure.entrypoints.handler;

import com.bootcamp.micro.capacity.domain.ports.api.CapacityServicePort;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.req.AssociateTechnologiesRequest;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.req.CapacityRequest;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.resp.CapacityResponse;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.resp.TechnologyResponse;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.mapper.CapacityDtoMapper;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.mapper.CapacityWithTechnologiesDtoMapper;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.mapper.TechnologyDtoMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@Slf4j
@RequiredArgsConstructor
public class CapacityHandlerImpl {
    
    private final CapacityServicePort servicePort;
    private final CapacityDtoMapper mapper;
    private final TechnologyDtoMapper technologyMapper;
    private final CapacityWithTechnologiesDtoMapper capacityWithTechnologiesMapper;

    public Mono<ServerResponse> registerCapacity(ServerRequest request) {
        return request.bodyToMono(CapacityRequest.class)
                .map(mapper::toModel)
                .flatMap(servicePort::registerCapacity)
                .map(mapper::toResponse)
                .flatMap(response -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(response));
    }

    public Mono<ServerResponse> associateTechnologies(ServerRequest request) {
        Long capacityId = Long.valueOf(request.pathVariable("id"));
        return request.bodyToMono(AssociateTechnologiesRequest.class)
                .flatMap(req -> servicePort.associateTechnologies(capacityId, req.getTechnologyIds()))
                .then(ServerResponse.ok().build());
    }

    public Mono<ServerResponse> getTechnologiesByCapacity(ServerRequest request) {
        Long capacityId = Long.valueOf(request.pathVariable("id"));
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(servicePort.getTechnologiesByCapacity(capacityId)
                        .map(technologyMapper::toResponse), TechnologyResponse.class);
    }



    public Mono<ServerResponse> getCapacitiesWithTechnologies(ServerRequest request) {
        int page = Integer.parseInt(request.queryParam("page").orElse("0"));
        int size = Integer.parseInt(request.queryParam("size").orElse("10"));
        String sortBy = request.queryParam("sortBy").orElse("name");
        String sortDir = request.queryParam("sortDir").orElse("asc");

        return servicePort.getCapacitiesWithTechnologies(page, size, sortBy, sortDir)
                .map(capacityWithTechnologiesMapper::toPagedResponse)
                .flatMap(response -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(response));
    }
}