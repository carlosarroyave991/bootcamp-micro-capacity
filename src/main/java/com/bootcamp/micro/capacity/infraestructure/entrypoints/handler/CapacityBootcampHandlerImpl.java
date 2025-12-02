package com.bootcamp.micro.capacity.infraestructure.entrypoints.handler;

import com.bootcamp.micro.capacity.domain.ports.api.CapacityBootcampServicePort;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.req.AssociateCapacitiesRequest;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.resp.BootcampWithCapacitiesResponse;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.resp.CapacityBootcampResponse;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.resp.TechnologySummaryResponse;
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
public class CapacityBootcampHandlerImpl {
    
    private final CapacityBootcampServicePort servicePort;

    public Mono<ServerResponse> associateCapacitiesToBootcamp(ServerRequest request) {
        //Long bootcampId = Long.valueOf(request.pathVariable("bootcampId"));
        return request.bodyToMono(AssociateCapacitiesRequest.class)
                .flatMap(req -> servicePort.associateCapacitiesToBootcamp(req.getBootcampId(), req.getCapacityIds()))
                .then(ServerResponse.ok().build());
    }

    public Mono<ServerResponse> getCapacitiesByBootcamp(ServerRequest request) {
        Long bootcampId = Long.valueOf(request.pathVariable("bootcampId"));
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(servicePort.getCapacitiesByBootcamp(bootcampId), Object.class);
    }

    public Mono<ServerResponse> getAllCapacitiesWithTechnologies(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(servicePort.getAllCapacitiesWithTechnologies()
                        .map(this::toBootcampWithCapacitiesResponse), 
                      BootcampWithCapacitiesResponse.class);
    }

    private BootcampWithCapacitiesResponse toBootcampWithCapacitiesResponse(com.bootcamp.micro.capacity.domain.model.BootcampWithCapacitiesModel model) {
        return new BootcampWithCapacitiesResponse(
                model.getBootcampId(),
                model.getCapacities().stream()
                        .map(this::toCapacityBootcampResponse)
                        .toList()
        );
    }

    private CapacityBootcampResponse toCapacityBootcampResponse(com.bootcamp.micro.capacity.domain.model.CapacityBootcampModel model) {
        return new CapacityBootcampResponse(
                model.getId(),
                model.getName(),
                model.getBootcampId(),
                model.getTechnologies().stream()
                        .map(tech -> new TechnologySummaryResponse(tech.getId(), tech.getName()))
                        .toList()
        );
    }
}