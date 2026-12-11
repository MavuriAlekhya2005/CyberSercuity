package com.example.vcube.CybersecurityIncident.controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.vcube.CybersecurityIncident.model.IncidentReport;
import com.example.vcube.CybersecurityIncident.repo.CyberIndicidentRepo;
@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/Cyber")
public class CyberIncidentController {
	@Autowired
	CyberIndicidentRepo cyberIncidentRepo;
	
	@PostMapping("/create")
	IncidentReport createIncidentInfo(@RequestBody IncidentReport ci){
		return cyberIncidentRepo.save(ci);
	}
	@GetMapping("/getIncident")
		List<IncidentReport> getAllCyberIncidentInfo(){
			return cyberIncidentRepo.findAll();	
		}
	
	@GetMapping("/getIncident/{id}")
	IncidentReport getAllCyberIncidentInfo(@PathVariable Integer id) {
		return  cyberIncidentRepo.findById(id).get();
	}
	@DeleteMapping("/deleteIncident/{id}")
	String  getdeleteCyberIncidentInfo(@PathVariable Integer id) {
		 cyberIncidentRepo.deleteById(id);
		return "Deleted succesfully";
	}
	
	@PutMapping("/update/{id}")
	IncidentReport updateCyberIncidentInfo(@RequestBody IncidentReport c,@PathVariable Integer id) {
		IncidentReport cpfromdb= cyberIncidentRepo.findById(id).get();
		cpfromdb.setId(c.getId());
		cpfromdb.setTitle(c.getTitle());
		cpfromdb.setDescription(c.getDescription());
		cpfromdb.setIncidentType(c.getIncidentType());
		cpfromdb.setSeverity(c.getSeverity());
		cpfromdb.setReportedBy(c.getReportedBy());
		cpfromdb.setStatus(c.getStatus());
		cpfromdb.setIncidentDate(c.getIncidentDate());
		return cyberIncidentRepo.save(cpfromdb);
	}

}
