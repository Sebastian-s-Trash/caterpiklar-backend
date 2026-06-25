package com.atlassian.platform.requests.infrastructure.persistence.jpa.adapters;

import com.atlassian.platform.requests.domain.model.aggregates.AccessRequest;
import com.atlassian.platform.requests.domain.repositories.AccessRequestRepository;
import com.atlassian.platform.requests.infrastructure.persistence.jpa.entities.AccessRequestPersistenceEntity;
import com.atlassian.platform.requests.infrastructure.persistence.jpa.repositories.AccessRequestJpaRepository;
import org.springframework.stereotype.Component;

@Component
public class AccessRequestRepositoryAdapter implements AccessRequestRepository {

    private final AccessRequestJpaRepository jpaRepository;

    public AccessRequestRepositoryAdapter(AccessRequestJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public AccessRequest save(AccessRequest accessRequest) {
        var entity = new AccessRequestPersistenceEntity();

        var savedEntity = jpaRepository.save(entity);

        return accessRequest;
    }

    @Override
    public boolean existsByEmployeeIdAndRequestedSystemAndStatus(Long employeeId, String systemName, String status){
        return jpaRepository.existsByEmployeeIdAndRequestedSystemAndStatus(employeeId, systemName, status);
    }

}
