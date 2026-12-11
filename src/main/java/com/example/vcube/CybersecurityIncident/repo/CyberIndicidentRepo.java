package com.example.vcube.CybersecurityIncident.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.vcube.CybersecurityIncident.model.IncidentReport;

@Repository
public interface CyberIndicidentRepo extends JpaRepository<IncidentReport, Integer> {

}
