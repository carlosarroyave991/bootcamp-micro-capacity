package com.bootcamp.micro.capacity.infraestructure.entrypoints.mapper;

import com.bootcamp.micro.capacity.domain.model.TechnologyModel;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.resp.TechnologyResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TechnologyDtoMapper {
    
    TechnologyModel toModel(TechnologyResponse response);
    
    TechnologyResponse toResponse(TechnologyModel model);
}