package com.aravena.dotcontrol.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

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

    @ManyToOne
    @JoinColumn(name = "type_resolution_id")
    private TypeResolution typeResolution;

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

    public TypeResolution getTypeResolution() {
        return typeResolution;
    }

    public void setTypeResolution(TypeResolution typeResolution) {
        this.typeResolution = typeResolution;
    }
}
