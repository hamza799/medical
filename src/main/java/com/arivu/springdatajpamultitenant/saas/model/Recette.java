package com.arivu.springdatajpamultitenant.saas.model;


import java.time.LocalDateTime;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

import com.fasterxml.jackson.annotation.JsonBackReference;


@Entity
public class Recette {

	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	
	
	private String tarifConsultation ; 
	private String modepaiement;
	private String remarque ;
	private LocalDateTime LocalDateTime;
	
	private int state_of_delete;
	
	
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JsonBackReference
    private Patient2 patient;

	

	public Recette() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Recette(Long id, String tarifConsultation, String modepaiement, String remarque,
			java.time.LocalDateTime localDateTime, int state_of_delete, Patient2 patient) {
		super();
		this.id = id;
		this.tarifConsultation = tarifConsultation;
		this.modepaiement = modepaiement;
		this.remarque = remarque;
		LocalDateTime = localDateTime;
		this.state_of_delete = state_of_delete;
		this.patient = patient;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public LocalDateTime getLocalDateTime() {
		return LocalDateTime;
	}

	public void setLocalDateTime(LocalDateTime localDateTime) {
		LocalDateTime = localDateTime;
	}

	public Patient2 getPatient() {
		return patient;
	}

	public void setPatient(Patient2 patient) {
		this.patient = patient;
	}

	public int getstate_of_delete() {
		return state_of_delete;
	}

	public void setstate_of_delete(int state_of_delete) {
		this.state_of_delete = state_of_delete;
	}

	

	
	
}
