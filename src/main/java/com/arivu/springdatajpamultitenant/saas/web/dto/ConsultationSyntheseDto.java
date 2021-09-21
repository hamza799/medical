package com.arivu.springdatajpamultitenant.saas.web.dto;

import java.time.LocalDateTime;


import org.springframework.format.annotation.DateTimeFormat;



public class ConsultationSyntheseDto {

	
	private  Long idconsult; 
	private Long  namepatient;
	
	
	
	 @DateTimeFormat(pattern = "yyyy-MM-dd'T'HH:mm")
	private LocalDateTime  dateconsult;
	

		private String signe_generaux_mesure;
		
		private String signe_generaux_observation;
		
		
		private String signe_generaux_cardio ; 
		
		
		private String reveue_system_pulmonaire;
		
		private String reveue_system_abdomen;
		
		private String reveue_system_neurologique;
		
		private String reveue_system_osteoarticulaire; 
		
		private String reveue_system_uronephrologique ; 
		
		private String reveue_system_gynecologique;
		
		private String 	reveue_system_cutaneo_muqueux;
		
		private String reveue_system_aire_ganglionnaire;
		
		private String reveue_system_endocrinologique;
		
		private String reveue_system_ophttalmologique;
		
		private String reveue_system_ortohinolarynge_stomalogique;
		
		private String reveue_system_mental; 
	 
	    private String autre ;
	    
	    
	private String description;

	


    

	public ConsultationSyntheseDto(Long idconsult, Long namepatient, LocalDateTime dateconsult,
			String signe_generaux_mesure, String signe_generaux_observation, String signe_generaux_cardio,
			String reveue_system_pulmonaire, String reveue_system_abdomen, String reveue_system_neurologique,
			String reveue_system_osteoarticulaire, String reveue_system_uronephrologique,
			String reveue_system_gynecologique, String reveue_system_cutaneo_muqueux,
			String reveue_system_aire_ganglionnaire, String reveue_system_endocrinologique,
			String reveue_system_ophttalmologique, String reveue_system_ortohinolarynge_stomalogique,
			String reveue_system_mental, String autre, String description) {
		super();
		this.idconsult = idconsult;
		this.namepatient = namepatient;
		this.dateconsult = dateconsult;
		this.signe_generaux_mesure = signe_generaux_mesure;
		this.signe_generaux_observation = signe_generaux_observation;
		this.signe_generaux_cardio = signe_generaux_cardio;
		this.reveue_system_pulmonaire = reveue_system_pulmonaire;
		this.reveue_system_abdomen = reveue_system_abdomen;
		this.reveue_system_neurologique = reveue_system_neurologique;
		this.reveue_system_osteoarticulaire = reveue_system_osteoarticulaire;
		this.reveue_system_uronephrologique = reveue_system_uronephrologique;
		this.reveue_system_gynecologique = reveue_system_gynecologique;
		this.reveue_system_cutaneo_muqueux = reveue_system_cutaneo_muqueux;
		this.reveue_system_aire_ganglionnaire = reveue_system_aire_ganglionnaire;
		this.reveue_system_endocrinologique = reveue_system_endocrinologique;
		this.reveue_system_ophttalmologique = reveue_system_ophttalmologique;
		this.reveue_system_ortohinolarynge_stomalogique = reveue_system_ortohinolarynge_stomalogique;
		this.reveue_system_mental = reveue_system_mental;
		this.autre = autre;
		this.description = description;
	}

	public ConsultationSyntheseDto() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Long getIdconsult() {
		return idconsult;
	}

	public void setIdconsult(Long long1) {
		this.idconsult = long1;
	}

	public Long getNamepatient() {
		return namepatient;
	}

	public void setNamepatient(Long namepatient) {
		this.namepatient = namepatient;
	}

	public LocalDateTime getDateconsult() {
		return dateconsult;
	}

	public void setDateconsult(LocalDateTime dateconsult) {
		this.dateconsult = dateconsult;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getSigne_generaux_mesure() {
		return signe_generaux_mesure;
	}

	public void setSigne_generaux_mesure(String signe_generaux_mesure) {
		this.signe_generaux_mesure = signe_generaux_mesure;
	}

	public String getSigne_generaux_observation() {
		return signe_generaux_observation;
	}

	public void setSigne_generaux_observation(String signe_generaux_observation) {
		this.signe_generaux_observation = signe_generaux_observation;
	}

	public String getReveue_system_pulmonaire() {
		return reveue_system_pulmonaire;
	}

	public void setReveue_system_pulmonaire(String reveue_system_pulmonaire) {
		this.reveue_system_pulmonaire = reveue_system_pulmonaire;
	}

	public String getReveue_system_abdomen() {
		return reveue_system_abdomen;
	}

	public void setReveue_system_abdomen(String reveue_system_abdomen) {
		this.reveue_system_abdomen = reveue_system_abdomen;
	}

	public String getReveue_system_neurologique() {
		return reveue_system_neurologique;
	}

	public void setReveue_system_neurologique(String reveue_system_neurologique) {
		this.reveue_system_neurologique = reveue_system_neurologique;
	}

	public String getReveue_system_osteoarticulaire() {
		return reveue_system_osteoarticulaire;
	}

	public void setReveue_system_osteoarticulaire(String reveue_system_osteoarticulaire) {
		this.reveue_system_osteoarticulaire = reveue_system_osteoarticulaire;
	}

	public String getReveue_system_uronephrologique() {
		return reveue_system_uronephrologique;
	}

	public void setReveue_system_uronephrologique(String reveue_system_uronephrologique) {
		this.reveue_system_uronephrologique = reveue_system_uronephrologique;
	}

	public String getReveue_system_gynecologique() {
		return reveue_system_gynecologique;
	}

	public void setReveue_system_gynecologique(String reveue_system_gynecologique) {
		this.reveue_system_gynecologique = reveue_system_gynecologique;
	}

	public String getReveue_system_cutaneo_muqueux() {
		return reveue_system_cutaneo_muqueux;
	}

	public void setReveue_system_cutaneo_muqueux(String reveue_system_cutaneo_muqueux) {
		this.reveue_system_cutaneo_muqueux = reveue_system_cutaneo_muqueux;
	}

	public String getReveue_system_aire_ganglionnaire() {
		return reveue_system_aire_ganglionnaire;
	}

	public void setReveue_system_aire_ganglionnaire(String reveue_system_aire_ganglionnaire) {
		this.reveue_system_aire_ganglionnaire = reveue_system_aire_ganglionnaire;
	}

	public String getReveue_system_endocrinologique() {
		return reveue_system_endocrinologique;
	}

	public void setReveue_system_endocrinologique(String reveue_system_endocrinologique) {
		this.reveue_system_endocrinologique = reveue_system_endocrinologique;
	}

	public String getReveue_system_ophttalmologique() {
		return reveue_system_ophttalmologique;
	}

	public void setReveue_system_ophttalmologique(String reveue_system_ophttalmologique) {
		this.reveue_system_ophttalmologique = reveue_system_ophttalmologique;
	}

	public String getReveue_system_ortohinolarynge_stomalogique() {
		return reveue_system_ortohinolarynge_stomalogique;
	}

	public void setReveue_system_ortohinolarynge_stomalogique(String reveue_system_ortohinolarynge_stomalogique) {
		this.reveue_system_ortohinolarynge_stomalogique = reveue_system_ortohinolarynge_stomalogique;
	}

	public String getReveue_system_mental() {
		return reveue_system_mental;
	}

	public void setReveue_system_mental(String reveue_system_mental) {
		this.reveue_system_mental = reveue_system_mental;
	}

	public String getSigne_generaux_cardio() {
		return signe_generaux_cardio;
	}

	public void setSigne_generaux_cardio(String signe_generaux_cardio) {
		this.signe_generaux_cardio = signe_generaux_cardio;
	}

	public String getAutre() {
		return autre;
	}

	public void setAutre(String autre) {
		this.autre = autre;
	}

	
	}