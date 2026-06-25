package com.atlassian.platform.requests.domain.model.aggregates;

import com.atlassian.platform.requests.domain.model.commands.CreateAccessRequestCommand;
import com.atlassian.platform.requests.domain.model.valueobjects.*;
import com.atlassian.platform.shared.domain.model.aggregates.AbstractDomainAggregateRoot;
import com.atlassian.platform.shared.domain.model.valueobjects.AccessPeriod;

import java.time.LocalDateTime;

public class AccessRequest extends AbstractDomainAggregateRoot<AccessRequest> {

    private Long id;
    private Long employeeId;
    private SystemName requestedSystem;
    private AccessLevel accessLevel;
    private Justification justification;
    private AccessPeriod accessPeriod;
    private RequestStatus status;
    private LocalDateTime requestedAt;

    public AccessRequest(CreateAccessRequestCommand command) {

        this.employeeId = command.EmployeeId();
        this.requestedSystem = SystemName.valueOf(command.RequestedSystem());
        this.accessLevel = AccessLevel.valueOf(command.AccessLevel());
        this.justification = new Justification(command.Justification());
        this.accessPeriod= new AccessPeriod(command.startDate(), command.endDate());

        this.status = RequestStatus.PENDING;
        this.requestedAt = LocalDateTime.now();

        if(this.requestedSystem == SystemName.BITBUCKET & AccessLevel.ADMIN.equals(this.accessLevel)){
            throw new IllegalArgumentException("The system BITREQUEST can not be admin access");
        }
    }

    public Long getId() {
        return id;
    }

    public Long getEmployeeId() {
        return employeeId;
    }

    public AccessLevel getAccessLevel() {
        return accessLevel;
    }

    public SystemName getRequestedSystem() {
        return requestedSystem;
    }

    public Justification getJustification() {
        return justification;
    }

    public AccessPeriod getAccessPeriod() {
        return accessPeriod;
    }

    public RequestStatus getStatus() {
        return status;
    }

    public LocalDateTime getRequestedAt() {
        return requestedAt;
    }
}
