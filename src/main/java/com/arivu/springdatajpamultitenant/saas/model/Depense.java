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
public class Depense {

	
	
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	
	
	private String motifdepense ; 
	private String montant ; 
	private String remarqueDepense ;
	
	
	private LocalDateTime depenseLocalDateTime;
	
	
	int state_of_delete ; 
	
	
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JsonBackReference
    private Patient2 patient;

	

	public Depense(Long id, String motifdepense, String montant, String remarqueDepense,
			LocalDateTime depenseLocalDateTime, int state_of_delete, Patient2 patient) {
		super();
		this.id = id;
		this.motifdepense = motifdepense;
		this.montant = montant;
		this.remarqueDepense = remarqueDepense;
		this.depenseLocalDateTime = depenseLocalDateTime;
		this.state_of_delete = state_of_delete;
		this.patient = patient;
	}

	public Depense() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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

	public Patient2 getPatient() {
		return patient;
	}

	public void setPatient(Patient2 patient) {
		this.patient = patient;
	}

	public int isState_of_delete() {
		return state_of_delete;
	}

	public void setState_of_delete(int state_of_delete) {
		this.state_of_delete = state_of_delete;
	}
	
	
	
	
	
	
}
