package com.bootcamp.micro.capacity.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@NoArgsConstructor
@AllArgsConstructor
public class CapacityWithTechnologiesModel {
    private Long id;
    private String name;
    private List<TechnologySummaryModel> technologies;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public List<TechnologySummaryModel> getTechnologies() {
        return technologies;
    }

    public void setTechnologies(List<TechnologySummaryModel> technologies) {
        this.technologies = technologies;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}