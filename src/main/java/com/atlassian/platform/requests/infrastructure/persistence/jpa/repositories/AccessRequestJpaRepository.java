package com.atlassian.platform.requests.infrastructure.persistence.jpa.repositories;

import com.atlassian.platform.requests.domain.model.aggregates.AccessRequest;
import com.atlassian.platform.requests.domain.model.valueobjects.RequestStatus;
import com.atlassian.platform.requests.infrastructure.persistence.jpa.entities.AccessRequestPersistenceEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccessRequestJpaRepository extends JpaRepository<AccessRequestPersistenceEntity, Long> {

    boolean existsByEmployeeIdAndRequestedSystemAndStatus(Long employeeId, String systemName, String status);

}
