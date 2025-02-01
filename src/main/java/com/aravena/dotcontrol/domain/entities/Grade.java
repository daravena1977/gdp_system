package com.aravena.dotcontrol.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "grades")
public class Grade {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 2)
    @Column(unique = true)
    private String grade;

    @OneToMany(mappedBy = "grade", fetch = FetchType.LAZY)
    private List<Position> positions = new ArrayList<>();

    public Grade() {
    }


}
