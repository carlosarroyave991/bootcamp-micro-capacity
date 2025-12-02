package com.bootcamp.micro.capacity.domain.model;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
public class CapacityBootcampModel {
    private Long id;
    private String name;
    private Long bootcampId;
    private List<TechnologySummaryModel> technologies;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getBootcampId() {
        return bootcampId;
    }

    public void setBootcampId(Long bootcampId) {
        this.bootcampId = bootcampId;
    }

    public List<TechnologySummaryModel> getTechnologies() {
        return technologies;
    }

    public void setTechnologies(List<TechnologySummaryModel> technologies) {
        this.technologies = technologies;
    }
}