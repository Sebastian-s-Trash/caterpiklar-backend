package com.atlassian.platform.requests.domain.model.commands;

import java.time.LocalDateTime;

public record CreateAccessRequestCommand(
        Long EmployeeId,
        String RequestedSystem,
        String AccessLevel,
        String Justification,
        LocalDateTime startDate,
        LocalDateTime endDate
) {
}
