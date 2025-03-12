package com.aravena.dotcontrol.domain.entities;

import com.aravena.dotcontrol.util.enums.LegalQuality;
import com.aravena.dotcontrol.util.enums.PerformanceQuality;
import com.aravena.dotcontrol.util.enums.Tier;
import jakarta.persistence.Entity;

@Entity
public class AssistantPosition extends Position{
    public AssistantPosition() {
    }

    public AssistantPosition(JobTitle jobTitle, Grade grade, LegalQuality legalQuality, PerformanceQuality performanceQuality, Department department) {
        super(jobTitle, grade, legalQuality, performanceQuality, department);

        setTier(Tier.AUXILIAR);
    }
}
