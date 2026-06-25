package com.atlassian.platform.requests.rest;

import com.atlassian.platform.requests.domain.services.AccessRequestCommandService;
import com.atlassian.platform.requests.rest.resources.AccessRequestResource;
import com.atlassian.platform.requests.rest.resources.CreateAccessRequestResource;
import com.atlassian.platform.requests.rest.transform.AccessRequestResourceFromEntityAssembler;
import com.atlassian.platform.requests.rest.transform.CreateAccessRequestCommandFromResourceAssembler;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/v1/employees/{employeeId}/access-requests", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name="Employee Access Requests", description="Endpoints para solucitudes de acceso")
public class EmployeeAccessRequestsController {

    private final AccessRequestCommandService accessRequestCommandService;

    public EmployeeAccessRequestsController(AccessRequestCommandService accessRequestCommandService) {
        this.accessRequestCommandService = accessRequestCommandService;
    }

    @PostMapping
    public ResponseEntity<AccessRequestResource> createAccessRequest(
            @PathVariable Long employeeId,
            @RequestBody @Valid CreateAccessRequestResource resource
    ){
        var command = CreateAccessRequestCommandFromResourceAssembler.toCommandFromResource(employeeId, resource);

        var accessRequest = accessRequestCommandService.handle(command);

        if(accessRequest.isEmpty()){
            return ResponseEntity.badRequest().build();
        }

        var accessRequestResource = AccessRequestResourceFromEntityAssembler.toResourceFromEntity(accessRequest.get());

        return new ResponseEntity<>(accessRequestResource, HttpStatus.CREATED);
    }

}
