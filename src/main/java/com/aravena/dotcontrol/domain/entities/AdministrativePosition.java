package com.aravena.dotcontrol.domain.entities;

import com.aravena.dotcontrol.util.enums.LegalQuality;
import com.aravena.dotcontrol.util.enums.PerformanceQuality;
import com.aravena.dotcontrol.util.enums.Tier;
import jakarta.persistence.Entity;

@Entity
public class AdministrativePosition extends Position{
    private Boolean isJudicialReceiver;

    public AdministrativePosition() {
    }

    public AdministrativePosition(JobTitle jobTitle, Grade grade, LegalQuality legalQuality,
                                  PerformanceQuality performanceQuality, Department department, Boolean isJudicialReceiver) {
        super(jobTitle, grade, legalQuality, performanceQuality, department);
        this.isJudicialReceiver = isJudicialReceiver;

        setTier(Tier.ADMINISTRATIVO);
    }

    public Boolean getJudicialReceiver() {
        return isJudicialReceiver;
    }

    public void setJudicialReceiver(Boolean judicialReceiver) {
        this.isJudicialReceiver = judicialReceiver;
    }
}
