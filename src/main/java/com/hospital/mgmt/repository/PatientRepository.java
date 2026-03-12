package com.hospital.mgmt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hospital.mgmt.entity.Patient;


@Repository
public interface PatientRepository extends JpaRepository<Patient, Long>    
{

}
