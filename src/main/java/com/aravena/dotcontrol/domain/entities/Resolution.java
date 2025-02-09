package com.aravena.dotcontrol.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "resolutions")
public class Resolution {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 4)
    private Integer number;

    @ManyToOne
    @JoinColumn(name = "type_resolution_id")
    private TypeResolution typeResolution;

    @ManyToOne
    @JoinColumn(name = "topic_resolution_id")
    private TopicResolution topicResolution;

    public Resolution() {
    }

    public Resolution(Integer number) {
        this.number = number;
    }

    public Long getId() {
        return id;
    }

    public Integer getNumber() {
        return number;
    }

    public void setNumber(Integer number) {
        this.number = number;
    }

    public TypeResolution getTypeResolution() {
        return typeResolution;
    }

    public void setTypeResolution(TypeResolution typeResolution) {
        this.typeResolution = typeResolution;
    }

    public TopicResolution getTopicResolution() {
        return topicResolution;
    }

    public void setTopicResolution(TopicResolution topicResolution) {
        this.topicResolution = topicResolution;
    }


}
