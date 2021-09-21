package com.arivu.springdatajpamultitenant.saas.model;

import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;

@Entity
public class Patient2 {

	
	
	@Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long idonglet;
	

	private String name;
	
	private String email;
	
	private String numtelephone;
	
	private String ville;
	
	private String cin;
	
	private String adresse;
	
	private int state_of_delete;

	 @JsonIgnore
	 @OneToMany(cascade = CascadeType.ALL,
	            fetch = FetchType.LAZY,
	            mappedBy = "patient")
	 @JsonManagedReference
	 private Collection<consultation_synthese> consult;
	 
	 
	 @OneToMany(cascade = CascadeType.ALL,
	            fetch = FetchType.LAZY,
	            mappedBy = "patient")
	 @JsonManagedReference
	 private Collection<fichePatient> fichepatient;
	 
	 
	 

	 @OneToMany(cascade = CascadeType.ALL,
	            fetch = FetchType.LAZY,
	            mappedBy = "patient")
	 @JsonManagedReference
	 private Collection<Recette> recette;
	 
	 

	 @OneToMany(cascade = CascadeType.ALL,
	            fetch = FetchType.LAZY,
	            mappedBy = "patient")
	 @JsonManagedReference
	 private Collection<Depense> depense;
	
	
	 


	




	public Patient2() {
		super();
		// TODO Auto-generated constructor stub
	}




	public Patient2(Long idonglet, String name, String email, String numtelephone, String ville, String cin,
			String adresse, int state_of_delete, Collection<consultation_synthese> consult,
			Collection<fichePatient> fichepatient, Collection<Recette> recette, Collection<Depense> depense) {
		super();
		this.idonglet = idonglet;
		this.name = name;
		this.email = email;
		this.numtelephone = numtelephone;
		this.ville = ville;
		this.cin = cin;
		this.adresse = adresse;
		this.state_of_delete = state_of_delete;
		this.consult = consult;
		this.fichepatient = fichepatient;
		this.recette = recette;
		this.depense = depense;
	}




	public Collection<Depense> getDepense() {
		return depense;
	}




	public void setDepense(Collection<Depense> depense) {
		this.depense = depense;
	}




	public Long getIdonglet() {
		return idonglet;
	}

	public void setIdonglet(Long idonglet) {
		this.idonglet = idonglet;
	}

	public String getAdresse() {
		return adresse;
	}

	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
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

	public String getVille() {
		return ville;
	}

	public void setVille(String ville) {
		this.ville = ville;
	}

	public String getCin() {
		return cin;
	}

	public void setCin(String cin) {
		this.cin = cin;
	}

	public Collection<consultation_synthese> getConsult() {
		return consult;
	}

	public void setConsult(Collection<consultation_synthese> consult) {
		this.consult = consult;
	}





	public Collection<fichePatient> getFichepatient() {
		return fichepatient;
	}





	public void setFichepatient(Collection<fichePatient> fichepatient) {
		this.fichepatient = fichepatient;
	}







	public Collection<Recette> getRecette() {
		return recette;
	}







	public void setRecette(Collection<Recette> recette) {
		this.recette = recette;
	}




	public int getstate_of_delete() {
		return state_of_delete;
	}




	public void setstate_of_delete(int state_of_delete) {
		this.state_of_delete = state_of_delete;
	}
	
	
	
	
}
