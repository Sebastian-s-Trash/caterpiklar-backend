package com.atlassian.platform.requests.domain.repositories;

import com.atlassian.platform.requests.domain.model.aggregates.AccessRequest;
import com.atlassian.platform.requests.domain.model.valueobjects.SystemName;

import java.util.Optional;

public interface AccessRequestRepository {

    AccessRequest save(AccessRequest accessRequest);

    boolean existsByEmployeeIdAndRequestedSystemAndStatus(Long employeeId, String systemName, String status);

}
