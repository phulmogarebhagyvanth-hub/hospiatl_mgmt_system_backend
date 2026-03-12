package com.hospital.mgmt.doclogin.entity;



import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Setter
@Getter
@Table(name="Medicine")
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Medicine {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long id;
	@Column( name = "drug_name")
	private String drugName;
	private String stock;
	public Medicine(long id, String drugName, String stock) {
		
		this.id = id;
		this.drugName = drugName;
		this.stock = stock;
	}
	public Medicine() {
		
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public String getDrugName() {
		return drugName;
	}
	public void setDrugName(String drugName) {
		this.drugName = drugName;
	}
	public String getStock() {
		return stock;
	}
	public void setStock(String stock) {
		this.stock = stock;
	}
	@Override
	public String toString() {
		return "Medicine [id=" + id + ", drugName=" + drugName + ", stock=" + stock + "]";
	}
	
	
	
	
}
	
	
	
	
	
	
	
	
	

