package com.helpdesk.technicianservice.repository;

import com.helpdesk.technicianservice.entity.Technician;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TechnicianRepository extends JpaRepository<Technician, Long> {
}