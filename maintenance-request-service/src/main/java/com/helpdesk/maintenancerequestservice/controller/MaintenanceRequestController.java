package com.helpdesk.maintenancerequestservice.controller;

import com.helpdesk.maintenancerequestservice.entity.MaintenanceRequest;
import com.helpdesk.maintenancerequestservice.repository.MaintenanceRequestRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.List;

@RestController
@RequestMapping("/api/maintenance-requests")
public class MaintenanceRequestController {

    private final MaintenanceRequestRepository repository;
    private final RestClient restClient;

    public MaintenanceRequestController(
            MaintenanceRequestRepository repository,
            RestClient.Builder restClientBuilder) {

        this.repository = repository;
        this.restClient = restClientBuilder.build();
    }

    @PostMapping
    public MaintenanceRequest createRequest(
            @RequestBody MaintenanceRequest request) {
        return repository.save(request);
    }

    @GetMapping
    public List<MaintenanceRequest> getAllRequests() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public MaintenanceRequest getRequestById(@PathVariable Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Maintenance request not found"));
    }

    // Retrieve technician details from Technician Service
    @GetMapping("/{id}/technician")
    public Object getAssignedTechnician(@PathVariable Long id) {

        MaintenanceRequest request = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Maintenance request not found"));

        return restClient.get()
                .uri("http://technician-service/api/technicians/{technicianId}",
                        request.getTechnicianId())
                .retrieve()
                .body(Object.class);
    }
}