package com.hospital.mgmt.doclogin.controller;

import java.util.HashMap;
import java.util.Map;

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

import com.hospital.mgmt.doclogin.entity.Medicine;
import com.hospital.mgmt.doclogin.repository.MedicineRepository;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/v3")
public class MedicineController {
	
	
	@Autowired
	private MedicineRepository medicineRepository;


	
@PostMapping("/insert")
public Medicine createMdicine(@RequestBody Medicine medicine) {

	return medicineRepository.save(medicine);
	
 }
	
@GetMapping("medicine/{id}")
	public ResponseEntity<Medicine> getMedicineById(@PathVariable long id){
		
	Medicine medicine=medicineRepository.findById(id).orElseThrow(()->new RuntimeException("medicine id not found"+id ));
	return ResponseEntity.ok(medicine);
	}	
		
	@PutMapping("/medicine/{id}") 
    public ResponseEntity<Medicine> updateMedicine(@PathVariable long id,@RequestBody Medicine medicineDetails){
    	
		Medicine medicine=medicineRepository.findById(id).orElseThrow(()->new RuntimeException("medicine id not found"+id));
		
         medicine.setDrugName(medicineDetails.getDrugName());
         medicine.setStock(medicineDetails.getStock());
         
         return ResponseEntity.ok(medicine);
    
	}
	
	@DeleteMapping("/medicines/{id}")
	public ResponseEntity<Map<String, Boolean>> delete(@PathVariable long id){
		Medicine medicine=medicineRepository.findById(id).orElseThrow(()->new RuntimeException("medicine id not found"+id));
		
		medicineRepository.delete(medicine);
		
		Map<String, Boolean> response=new HashMap<String, Boolean>();
		response.put("Delete",Boolean.TRUE);
		return ResponseEntity.ok(response);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}

































