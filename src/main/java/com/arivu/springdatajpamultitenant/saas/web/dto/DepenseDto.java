package com.arivu.springdatajpamultitenant.saas.web.dto;

import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;

public class DepenseDto {

	
	
	private String motifdepense ; 
	private String montant ; 
	private String remarqueDepense ;
	
	@DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
	private LocalDateTime depenseLocalDateTime;
	
	private  long patientDepense ;

	public DepenseDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public DepenseDto(String motifdepense, String montant, String remarqueDepense, LocalDateTime depenseLocalDateTime,
			long patientDepense) {
		super();
		this.motifdepense = motifdepense;
		this.montant = montant;
		this.remarqueDepense = remarqueDepense;
		this.depenseLocalDateTime = depenseLocalDateTime;
		this.patientDepense = patientDepense;
	}

	public String getMotifdepense() {
		return motifdepense;
	}

	public void setMotifdepense(String motifdepense) {
		this.motifdepense = motifdepense;
	}

	public String getMontant() {
		return montant;
	}

	public void setMontant(String montant) {
		this.montant = montant;
	}

	public String getRemarqueDepense() {
		return remarqueDepense;
	}

	public void setRemarqueDepense(String remarqueDepense) {
		this.remarqueDepense = remarqueDepense;
	}

	public LocalDateTime getDepenseLocalDateTime() {
		return depenseLocalDateTime;
	}

	public void setDepenseLocalDateTime(LocalDateTime depenseLocalDateTime) {
		this.depenseLocalDateTime = depenseLocalDateTime;
	}

	public long getPatientDepense() {
		return patientDepense;
	}

	public void setPatientDepense(long patientDepense) {
		this.patientDepense = patientDepense;
	} 
	
	
	
	
}
