package com.aravena.dotcontrol.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "topics_resolutions")
public class TopicResolution {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 200)
    @Column(unique = true)
    private String name;

    @OneToMany(mappedBy = "topicResolution")
    private List<Resolution> resolutions = new ArrayList<>();

    @OneToMany
    private List<TypeResolution> typeResolutions = new ArrayList<>();

    public TopicResolution() {
    }

    public TopicResolution(String name) {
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

    public List<Resolution> getResolutions() {
        return resolutions;
    }

    public void setResolutions(List<Resolution> resolutions) {
        this.resolutions = resolutions;
    }

    public void addResolution(Resolution resolution){
        resolutions.add(resolution);
        resolution.setTopicResolution(this);
    }

    public List<TypeResolution> getTypeResolutions() {
        return typeResolutions;
    }

    public void setTypeResolutions(List<TypeResolution> typeResolutions) {
        this.typeResolutions = typeResolutions;
    }

    public void addTypeResolution(TypeResolution typeResolution) {
        typeResolutions.add(typeResolution);
        typeResolution.setTopicResolution(this);
    }
}
