package com.arivu.springdatajpamultitenant.saas.model;

import java.sql.Date;

import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
public class fichePatient {

	
	
	
	
	
	
	@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
	private Long id;
	
	
	
	private Date date ; 
	
	private String remarque ; 
	
	private String DescriptionA ; 
	
	private String DescriptionB ;
	
	private String Traitement ;
	
    private String ConsulInfoA ; 
	
	private String ConsultInfoB ;
	
	

	@ManyToOne(fetch = FetchType.LAZY)
	@JsonBackReference
    private Patient2 patient;
	

	

	public fichePatient(Long id, Date date, String remarque, String descriptionA, String descriptionB,
			String traitement, String consulInfoA, String consultInfoB, Patient2 patient) {
		super();
		this.id = id;
		this.date = date;
		this.remarque = remarque;
		DescriptionA = descriptionA;
		DescriptionB = descriptionB;
		Traitement = traitement;
		ConsulInfoA = consulInfoA;
		ConsultInfoB = consultInfoB;
		this.patient = patient;
	}



	public fichePatient() {
		super();
		// TODO Auto-generated constructor stub
	}

	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getRemarque() {
		return remarque;
	}

	public void setRemarque(String remarque) {
		this.remarque = remarque;
	}

	public String getDescriptionA() {
		return DescriptionA;
	}

	public void setDescriptionA(String descriptionA) {
		DescriptionA = descriptionA;
	}

	public String getDescriptionB() {
		return DescriptionB;
	}

	public void setDescriptionB(String descriptionB) {
		DescriptionB = descriptionB;
	}

	public String getTraitement() {
		return Traitement;
	}

	public void setTraitement(String traitement) {
		Traitement = traitement;
	}

	public String getConsulInfoA() {
		return ConsulInfoA;
	}

	public void setConsulInfoA(String consulInfoA) {
		ConsulInfoA = consulInfoA;
	}

	public String getConsultInfoB() {
		return ConsultInfoB;
	}

	public void setConsultInfoB(String consultInfoB) {
		ConsultInfoB = consultInfoB;
	}

	@Override
	public String toString() {
		return "fichePatient [id=" + id + ", date=" + date + ", remarque=" + remarque + ", DescriptionA=" + DescriptionA
				+ ", DescriptionB=" + DescriptionB + ", Traitement=" + Traitement + ", ConsulInfoA=" + ConsulInfoA
				+ ", ConsultInfoB=" + ConsultInfoB + "]";
	}



	public Patient2 getPatient() {
		return patient;
	}



	public void setPatient(Patient2 patient) {
		this.patient = patient;
	}
	
	
	
	
}
