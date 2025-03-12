package com.aravena.dotcontrol.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
public class Resolution {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 4)
    private Integer number;

    private LocalDate dateResolution;

    @ManyToOne
    @JoinColumn(name = "topic_resolution_id")
    private TopicResolution topicResolution;

    private Boolean isEeffective;

    public Resolution() {
    }

    public Resolution(Integer number) {
        this.number = number;

        this.isEeffective = true;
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

    public TopicResolution getTopicResolution() {
        return topicResolution;
    }

    public void setTopicResolution(TopicResolution topicResolution) {
        this.topicResolution = topicResolution;
    }

    public Boolean getEeffective() {
        return isEeffective;
    }

    public void setEeffective(Boolean eeffective) {
        isEeffective = eeffective;
    }
}
