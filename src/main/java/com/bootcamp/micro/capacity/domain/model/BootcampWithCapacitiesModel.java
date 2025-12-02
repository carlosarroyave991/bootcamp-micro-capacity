package com.bootcamp.micro.capacity.domain.model;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
public class BootcampWithCapacitiesModel {
    private Long bootcampId;
    private List<CapacityBootcampModel> capacities;

    public Long getBootcampId() {
        return bootcampId;
    }

    public void setBootcampId(Long bootcampId) {
        this.bootcampId = bootcampId;
    }

    public List<CapacityBootcampModel> getCapacities() {
        return capacities;
    }

    public void setCapacities(List<CapacityBootcampModel> capacities) {
        this.capacities = capacities;
    }
}