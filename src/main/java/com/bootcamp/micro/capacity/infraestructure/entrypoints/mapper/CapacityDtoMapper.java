package com.bootcamp.micro.capacity.infraestructure.entrypoints.mapper;

import com.bootcamp.micro.capacity.domain.model.CapacityModel;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.req.CapacityRequest;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.resp.CapacityResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CapacityDtoMapper {
    
    @Mapping(target = "id", ignore = true)
    //@Mapping(target = "technologyIds", ignore = true)
    CapacityModel toModel(CapacityRequest request);
    
    CapacityResponse toResponse(CapacityModel model);
}