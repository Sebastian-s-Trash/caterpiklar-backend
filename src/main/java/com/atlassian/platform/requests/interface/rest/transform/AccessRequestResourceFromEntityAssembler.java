package com.atlassian.platform.requests.rest.transform;

import com.atlassian.platform.requests.domain.model.aggregates.AccessRequest;
import com.atlassian.platform.requests.rest.resources.AccessRequestResource;

public class AccessRequestResourceFromEntityAssembler {

    public static AccessRequestResource toResourceFromEntity(AccessRequest entity){
        return new AccessRequestResource(entity.getId(),
                entity.getEmployeeId(),
                entity.getRequestedSystem().toString(),
                entity.getAccessLevel().toString(),
                entity.getJustification().toString(),
                entity.getAccessPeriod().startDate(),
                entity.getAccessPeriod().endDate(),
                entity.getStatus().toString(),
                entity.getRequestedAt());
    }

}
