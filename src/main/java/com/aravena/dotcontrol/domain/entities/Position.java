package com.aravena.dotcontrol.domain.entities;

import com.aravena.dotcontrol.util.enums.Tier;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "positions")
public class Position {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "job_title_id")
    @JsonIgnore
    private JobTitle jobTitle;

    @Enumerated(EnumType.STRING)
    private Tier tier;



    public JobTitle getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(JobTitle jobTitle) {
        this.jobTitle = jobTitle;
    }


}
