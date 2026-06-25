package com.atlassian.platform.requests.application.internal.commandservices;

import com.atlassian.platform.requests.domain.model.aggregates.AccessRequest;
import com.atlassian.platform.requests.domain.model.commands.CreateAccessRequestCommand;
import com.atlassian.platform.requests.domain.repositories.AccessRequestRepository;
import com.atlassian.platform.requests.domain.services.AccessRequestCommandService;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AccessRequestCommandServiceImpl implements AccessRequestCommandService {

    private final AccessRequestRepository accessRequestRepository;
    public AccessRequestCommandServiceImpl(AccessRequestRepository accessRequestRepository) {
        this.accessRequestRepository = accessRequestRepository;
    }

    @Override
    @Transactional
    public Optional<AccessRequest> handle(CreateAccessRequestCommand command){

        boolean existsPending = accessRequestRepository.existsByEmployeeIdAndRequestedSystemAndStatus(command.EmployeeId(), command.RequestedSystem(), "Pending");
        if (existsPending){
            throw new IllegalStateException("This employee have a pending request");
        }
        var accessRequest = new AccessRequest(command);
        var savedAccessRequest = accessRequestRepository.save(accessRequest);
        return Optional.of(savedAccessRequest);
    }
}
