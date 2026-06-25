package com.atlassian.platform.shared.domain.model.valueobjects;

import java.time.LocalDateTime;

public record AccessPeriod(LocalDateTime startDate, LocalDateTime endDate) {

    public AccessPeriod {

        if(startDate == null || endDate == null) throw new IllegalArgumentException("startDate and endDate cannot be null");

        if (startDate.isAfter(endDate)) throw new IllegalArgumentException("startDate cannot be after endDate");

    }

}
