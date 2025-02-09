package com.aravena.dotcontrol.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "types_resolutions")
public class TypeResolution {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 20)
    private String name;

    @OneToMany(mappedBy = "typeResolution", fetch = FetchType.LAZY)
    private List<TopicResolution> topicResolutions = new ArrayList<>();

    private List<Resolution> resolutions = new ArrayList<>();

    public TypeResolution() {
    }

    public TypeResolution(String name) {
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<TopicResolution> getTopicResolutions() {
        return topicResolutions;
    }

    public void setTopicResolutions(List<TopicResolution> topicResolutions) {
        this.topicResolutions = topicResolutions;
    }

    public void addTopicResolution(TopicResolution topicResolution) {
        this.topicResolutions.add(topicResolution);
        topicResolution.setTypeResolution(this);
    }

    public List<Resolution> getResolutions() {
        return resolutions;
    }

    public void setResolutions(List<Resolution> resolutions) {
        this.resolutions = resolutions;
    }

    public  void addResolution(Resolution resolution) {
        this.resolutions.add(resolution);
        resolution.setTypeResolution(this);
    }
}
