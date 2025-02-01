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

    public Grade(String grade) {
        this.grade = grade;
    }

    public Long getId() {
        return id;
    }

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public List<Position> getPositions() {
        return positions;
    }

    public void setPositions(List<Position> positions) {
        this.positions = positions;
    }

    public void addPosition(Position position) {
        positions.add(position);
        position.setGrade(this);
    }
}
