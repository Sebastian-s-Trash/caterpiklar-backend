package com.atlassian.platform.requests.domain.services;

import com.atlassian.platform.requests.domain.model.aggregates.AccessRequest;
import com.atlassian.platform.requests.domain.model.commands.CreateAccessRequestCommand;

import java.util.Optional;

public interface AccessRequestCommandService {
    Optional<AccessRequest> handle(CreateAccessRequestCommand command);
}
