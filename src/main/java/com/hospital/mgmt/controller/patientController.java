package com.hospital.mgmt.controller;

import java.util.List;

import javax.management.AttributeNotFoundException;

import org.aspectj.apache.bcel.Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hospital.mgmt.entity.Patient;
import com.hospital.mgmt.repository.PatientRepository;
import com.hospital.mgmt.services.PatientService;
import com.hospital.mgmt.services.impl.PatientServiceImpl;

@RestController
@RequestMapping("/api/v1")
@CrossOrigin(origins = "http://localhost:4200")
public class patientController {
     
	@Autowired
	private PatientServiceImpl patientService;
	@Autowired
    private PatientRepository patientRepository;


@PostMapping("/insert") 
public Patient createPatient(@RequestBody Patient patient) {
return patientService.createPatient(patient);
		
}
@GetMapping("/getAll")

public java.util.List<Patient> getAllPatient(){
	
	return patientService.getAll();
	
}

@GetMapping("/patient/{id}")
public ResponseEntity<Patient> getPatientById(@PathVariable long id) {

    Patient patient = patientRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Patient not found with id: " + id));

    return ResponseEntity.ok(patient);
}

@DeleteMapping("/delete/{id}")
public ResponseEntity<Void> deletePatient(@PathVariable long id) {
    patientService.deletePatient(id);
    return ResponseEntity.noContent().build(); // 204 No Content
    
}
@PutMapping("/patients/{id}")
 public ResponseEntity<Patient> updatePatientById(@PathVariable long id, @RequestBody Patient patientDetails) throws AttributeNotFoundException{
	 
	 Patient patient=patientRepository.findById(id).orElseThrow(()-> new AttributeNotFoundException("Patient not found with id :"+id));

     patient.setAge(patientDetails.getAge());
     patient.setName(patientDetails.getName());
     patient.setBlood(patientDetails.getBlood());
     patient.setDose(patientDetails.getDose());
     patient.setFees(patientDetails.getFees());
     patient.setPrescription(patientDetails.getPrescription());
     patient.setUrgency(patientDetails.getUrgency());
     
     Patient savePatient = patientRepository.save(patient);
     
     return ResponseEntity.ok(savePatient);
}
}
