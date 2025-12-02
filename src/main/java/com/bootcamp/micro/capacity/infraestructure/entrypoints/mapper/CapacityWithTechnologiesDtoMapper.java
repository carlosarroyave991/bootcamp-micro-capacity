package com.bootcamp.micro.capacity.infraestructure.entrypoints.mapper;

import com.bootcamp.micro.capacity.domain.model.CapacityWithTechnologiesModel;
import com.bootcamp.micro.capacity.domain.model.PagedCapacitiesModel;
import com.bootcamp.micro.capacity.domain.model.TechnologySummaryModel;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.resp.CapacityWithTechnologiesResponse;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.resp.PagedCapacitiesResponse;
import com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.resp.TechnologySummaryResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CapacityWithTechnologiesDtoMapper {
    
    CapacityWithTechnologiesResponse toResponse(CapacityWithTechnologiesModel model);
    
    TechnologySummaryResponse toSummaryResponse(TechnologySummaryModel model);
    
    PagedCapacitiesResponse toPagedResponse(PagedCapacitiesModel model);
}