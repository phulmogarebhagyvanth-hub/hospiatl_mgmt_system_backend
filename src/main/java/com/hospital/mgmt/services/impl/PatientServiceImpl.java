package com.hospital.mgmt.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hospital.mgmt.entity.Patient;
import com.hospital.mgmt.repository.PatientRepository;
import com.hospital.mgmt.services.PatientService;

@Service
public class PatientServiceImpl implements PatientService {
	
	@Autowired
	PatientRepository repository; 

	@Override
	public Patient createPatient(Patient patient) {
		
		return repository.save(patient);
	}

	@Override
	public List <Patient> getAll() {
		
		return repository.findAll();
	}

	@Override
	public void deletePatient(long id) {
        repository.deleteById(id);
        System.out.println("Patient deleted successfully with ID: " + id);
    }
}


