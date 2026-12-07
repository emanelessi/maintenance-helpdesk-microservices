package com.helpdesk.maintenancerequestservice.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "maintenance_requests")
public class MaintenanceRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String description;

    private String status = "PENDING";

    private String priority = "MEDIUM";

    private Long technicianId;

    public MaintenanceRequest() {
    }

    public MaintenanceRequest(String title, String description,
                              String priority, Long technicianId) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.technicianId = technicianId;
    }

    public Long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getPriority() {
        return priority;
    }

    public Long getTechnicianId() {
        return technicianId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public void setTechnicianId(Long technicianId) {
        this.technicianId = technicianId;
    }
}