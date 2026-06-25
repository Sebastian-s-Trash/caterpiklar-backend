package com.atlassian.platform.requests.rest.resources;

import java.time.LocalDateTime;

public record AccessRequestResource(
        Long id,
        Long employeeId,
        String requestedSystem,
        String accessLevel,
        String justification,
        LocalDateTime startDate,
        LocalDateTime endDate,
        String status,
        LocalDateTime requestedAt
) {
}
