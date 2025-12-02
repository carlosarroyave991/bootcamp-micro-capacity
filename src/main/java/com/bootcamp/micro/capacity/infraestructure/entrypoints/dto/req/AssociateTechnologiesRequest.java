package com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.req;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
public class AssociateTechnologiesRequest {
    private List<Long> technologyIds;

    public List<Long> getTechnologyIds() {
        return technologyIds;
    }

    public void setTechnologyIds(List<Long> technologyIds) {
        this.technologyIds = technologyIds;
    }
}