package com.bootcamp.micro.capacity.infraestructure.entrypoints.dto.resp;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
public class BootcampWithCapacitiesResponse {
    private Long bootcampId;
    private List<CapacityBootcampResponse> capacities;

    public Long getBootcampId() {
        return bootcampId;
    }

    public void setBootcampId(Long bootcampId) {
        this.bootcampId = bootcampId;
    }

    public List<CapacityBootcampResponse> getCapacities() {
        return capacities;
    }

    public void setCapacities(List<CapacityBootcampResponse> capacities) {
        this.capacities = capacities;
    }
}