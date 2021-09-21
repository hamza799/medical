package com.arivu.springdatajpamultitenant.saas.web.dto;

public class PatientAddDto {

	private long patientd; 
	
	private String name;
	
	
	private String cin;
	
	
	private String email;
	
	
	
	private String numtelephone;
	
	
	private String adresse;
	
	
	private String ville;


	public PatientAddDto() {
		super();
		// TODO Auto-generated constructor stub
	}


	public PatientAddDto(long patientd, String name, String cin, String email, String numtelephone, String adresse,
			String ville) {
		super();
		this.patientd = patientd;
		this.name = name;
		this.cin = cin;
		this.email = email;
		this.numtelephone = numtelephone;
		this.adresse = adresse;
		this.ville = ville;
	}


	public long getPatientd() {
		return patientd;
	}


	public void setPatientd(long patientd) {
		this.patientd = patientd;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getCin() {
		return cin;
	}


	public void setCin(String cin) {
		this.cin = cin;
	}


	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getNumtelephone() {
		return numtelephone;
	}


	public void setNumtelephone(String numtelephone) {
		this.numtelephone = numtelephone;
	}


	public String getAdresse() {
		return adresse;
	}


	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}


	public String getVille() {
		return ville;
	}


	public void setVille(String ville) {
		this.ville = ville;
	}
	
	

	
	
	
}
