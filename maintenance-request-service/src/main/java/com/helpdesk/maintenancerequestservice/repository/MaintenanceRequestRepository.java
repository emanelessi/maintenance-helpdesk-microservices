package com.helpdesk.maintenancerequestservice.repository;

import com.helpdesk.maintenancerequestservice.entity.MaintenanceRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MaintenanceRequestRepository
        extends JpaRepository<MaintenanceRequest, Long> {
}