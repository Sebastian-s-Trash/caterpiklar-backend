package com.atlassian.platform.requests.infrastructure.persistence.jpa.entities;

import com.atlassian.platform.requests.domain.model.valueobjects.RequestStatus;
import com.atlassian.platform.requests.domain.model.valueobjects.SystemName;
import com.atlassian.platform.requests.infrastructure.persistence.jpa.entities.embeddables.AccessPeriodEmbeddable;
import com.atlassian.platform.shared.infrastructure.persistence.jpa.entities.AuditableAbstractPersistenceEntity;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "access_requests")
public class AccessRequestPersistenceEntity extends AuditableAbstractPersistenceEntity {

    private Long employeeId;

    @Enumerated(EnumType.STRING)
    private SystemName requestedSystem;

    private String accessLevel;

    @Embedded
    private AccessPeriodEmbeddable accessPeriod;

    @Enumerated(EnumType.STRING)
    private RequestStatus status;

    private LocalDateTime requestedAt;
}
