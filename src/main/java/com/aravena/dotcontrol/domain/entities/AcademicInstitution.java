package com.aravena.dotcontrol.domain.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "academics_institutions")
public class AcademicInstitution {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Size(max = 100)
    @Column(unique = true)
    private String name;

    @OneToMany(mappedBy = "academicInstitution", fetch = FetchType.LAZY)
    private List<EmployeeProfession> employeeProfessions = new ArrayList<>();



    public AcademicInstitution() {
    }


}
