package com.arivu.springdatajpamultitenant.saas.web.dto;

import java.time.LocalDateTime;

import org.springframework.format.annotation.DateTimeFormat;



public class RecetteDto {

	
	
	@DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
	private LocalDateTime  LocalDateTimerecette ; 
	private String tarifConsultation ; 
	private String modepaiement;
	private String remarque ; 
	
	private long patientrecette ;

	public RecetteDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public RecetteDto(LocalDateTime localDateTimerecette, String tarifConsultation, String modepaiement,
			String remarque, long patientrecette) {
		super();
		LocalDateTimerecette = localDateTimerecette;
		this.tarifConsultation = tarifConsultation;
		this.modepaiement = modepaiement;
		this.remarque = remarque;
		this.patientrecette = patientrecette;
	}

	public LocalDateTime getLocalDateTimerecette() {
		return LocalDateTimerecette;
	}

	public void setLocalDateTimerecette(LocalDateTime localDateTimerecette) {
		LocalDateTimerecette = localDateTimerecette;
	}

	public String getTarifConsultation() {
		return tarifConsultation;
	}

	public void setTarifConsultation(String tarifConsultation) {
		this.tarifConsultation = tarifConsultation;
	}

	public String getModepaiement() {
		return modepaiement;
	}

	public void setModepaiement(String modepaiement) {
		this.modepaiement = modepaiement;
	}

	public String getRemarque() {
		return remarque;
	}

	public void setRemarque(String remarque) {
		this.remarque = remarque;
	}

	public long getPatientrecette() {
		return patientrecette;
	}

	public void setPatientrecette(long patientrecette) {
		this.patientrecette = patientrecette;
	}

	
	
}
