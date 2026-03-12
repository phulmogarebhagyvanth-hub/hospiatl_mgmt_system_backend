package com.hospital.mgmt.doclogin.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.management.AttributeNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.mgmt.doclogin.entity.Appointment;
import com.hospital.mgmt.doclogin.repository.AppointmentsRepository;
@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/v2")
public class AppointmentsController {

	@Autowired
	AppointmentsRepository AppointmentRepository;

	
	
	@PostMapping("/appointments")
  public Appointment createAppointment(@RequestBody Appointment appointment) {	

    return AppointmentRepository.save(appointment);
 }
	@GetMapping("/appointments")
	public List<Appointment> getAllAppointments (){
		
		return  AppointmentRepository.findAll();
				
		
	}
	
	
	@DeleteMapping("/appointments/{id}")
	public ResponseEntity<Map<String, Boolean>>deleateAppointment(@PathVariable long id) throws AttributeNotFoundException{
		
		Appointment appointment= AppointmentRepository.findById(id).orElseThrow(()->new AttributeNotFoundException("Appointment not found with id"+id));
	
		AppointmentRepository.delete(appointment);
		Map<String, Boolean> response=new HashMap<String, Boolean>();
		response.put("Deleted", Boolean.TRUE);
	
		return ResponseEntity.ok(response);
		
	}
}











	





