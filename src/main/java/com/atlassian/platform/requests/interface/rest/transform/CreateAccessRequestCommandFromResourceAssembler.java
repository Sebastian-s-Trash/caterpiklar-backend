package com.atlassian.platform.requests.rest.transform;

import com.atlassian.platform.requests.domain.model.commands.CreateAccessRequestCommand;
import com.atlassian.platform.requests.rest.resources.CreateAccessRequestResource;

public class CreateAccessRequestCommandFromResourceAssembler {

    public static CreateAccessRequestCommand toCommandFromResource(Long employeeId, CreateAccessRequestResource resource){
        return new CreateAccessRequestCommand(
                employeeId,
                resource.requestSystem(),
                resource.accessLevel(),
                resource.justification(),
                resource.startDate(),
                resource.endDate()
        );
    }
}
