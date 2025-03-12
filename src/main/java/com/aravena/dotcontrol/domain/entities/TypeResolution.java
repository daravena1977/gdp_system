package com.aravena.dotcontrol.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
public class TypeResolution {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(unique = true)
    private String name;

    @OneToMany
    @JoinColumn(name = "topic_resolution_id")
    private TopicResolution topicResolution;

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

    public TopicResolution getTopicResolution() {
        return topicResolution;
    }

    public void setTopicResolution(TopicResolution topicResolution) {
        this.topicResolution = topicResolution;
    }
}
