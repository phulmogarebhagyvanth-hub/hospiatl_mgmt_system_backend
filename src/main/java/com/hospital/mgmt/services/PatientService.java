package com.hospital.mgmt.services;

import java.util.List;

import com.hospital.mgmt.entity.Patient;

public interface PatientService {
	
	
	public Patient createPatient(Patient patient);
	
	public List<Patient> getAll();
	
	public void  deletePatient(long id);
	


}
