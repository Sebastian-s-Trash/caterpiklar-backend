package com.atlassian.platform.requests.infrastructure.persistence.jpa.entities.embeddables;

import com.atlassian.platform.shared.domain.model.valueobjects.AccessPeriod;
import jakarta.persistence.Embeddable;

import java.time.LocalDateTime;

@Embeddable
public class AccessPeriodEmbeddable {

    private LocalDateTime startDate;
    private LocalDateTime endDate;

    public AccessPeriodEmbeddable(){};

    public AccessPeriodEmbeddable(LocalDateTime startDate, LocalDateTime endDate) {
        this.startDate = startDate;
        this.endDate = endDate;
    }

    public LocalDateTime getEndDate() {
        return endDate;
    }

    public LocalDateTime getStartDate() {
        return startDate;
    }
}
