package com.arivu.springdatajpamultitenant.saas.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import com.fasterxml.jackson.annotation.JsonBackReference;

@Entity
public class dossier_medical {
	
	@Id
	private Long id;
	
	

	
	
	//Antecedent chirgugicaus
		private String antecedents_chirugicaux_intervention ;
		private String antecedents_chirugicaux_fracture;
		private String antecedents_chirugicaux_complications;
		private String antecedents_chirugicaux_autre;
		
		//Antecedent mededicaux
		private String antecedents_medicaux_maladies;
		private String antecedents_medicaux_hospitalisation_passe;
		//private String antecedents_medicaux_maladie_sexuellementtransmissible;
		private String antecedents_medicaux_trouble_psychique;
		private String antecedents_medicaux_surchargeponderale;
		private String antecedents_medicaux_surveillancemedicale;
		private String antecedents_medicaux_contextemaladie;
		private String antecedents_medicaux_autre;
		
		
		//Antecedent chez les femmes
	    private String antecedents_femme;
		/*
		 * private String antecedents_femme_regle; private String
		 * antecedents_femme__Contraception; private String antecedents_femme_grosses;
		 * private String antecedents_femme_interruptions; private String
		 * antecedents_femme_faussecouche; private String
		 * antecedents_femme_anomalie_pendant_grosses; private String
		 * antecedents_femme_accouchement; private String antecedents_femme_poids_né;
		 * private String antecedents_femme_apres_grosses;
		 */
	    
	    
	    //Antecedent allergiques 
	    private String antecedents_allergiques_terrainatomique;
	    private String antecedents_allergiques_accidentsallergiquepasse;
	    
	    //Antecedent familiaux
	    private String antecedents_familiaux; 
	  
	    //Traitements suivis
	    private String traitement_suivis_absorptionmedicament;
	    private String traitement_suivis_vaccinationajour;
	    
	    
	    //Habitus et mode de vie 
	    private String habitus_context_socioprofessionnel;
	    private String habitus_context_familial;
	    private String habitus_eventuelles_intoxications;
	    private String habitus_voyages_animaux_compagnie;
	    private String habitus_habitus_autre;
	    
	    
	    //Histoire de la maladie
	    private String histoire_maladie_debut;
	    private String histoire_maladie_qualite;
	    private String histoire_maladie_rythme;
	    private String histoire_maladie_intensite;
	    private String histoire_maladie_facteur;
	    private String histoire_maladie_manifestation;
	    private String histoire_maladie_autre;
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	private String allergieDescri;
	private String diagnosticDescri;
	
    private String autreDescri;
   // private long patientDossier;
    
    

	@ManyToOne(fetch = FetchType.LAZY)
	@JsonBackReference
    private Patient2 patient;



	public dossier_medical() {
		super();
		// TODO Auto-generated constructor stub
	}



	public dossier_medical(Long id, String antecedents_chirugicaux_intervention,
			String antecedents_chirugicaux_fracture, String antecedents_chirugicaux_complications,
			String antecedents_chirugicaux_autre, String antecedents_medicaux_maladies,
			String antecedents_medicaux_hospitalisation_passe, String antecedents_medicaux_trouble_psychique,
			String antecedents_medicaux_surchargeponderale, String antecedents_medicaux_surveillancemedicale,
			String antecedents_medicaux_contextemaladie, String antecedents_medicaux_autre, String antecedents_femme,
			String antecedents_allergiques_terrainatomique, String antecedents_allergiques_accidentsallergiquepasse,
			String antecedents_familiaux, String traitement_suivis_absorptionmedicament,
			String traitement_suivis_vaccinationajour, String habitus_context_socioprofessionnel,
			String habitus_context_familial, String habitus_eventuelles_intoxications,
			String habitus_voyages_animaux_compagnie, String habitus_habitus_autre, String histoire_maladie_debut,
			String histoire_maladie_qualite, String histoire_maladie_rythme, String histoire_maladie_intensite,
			String histoire_maladie_facteur, String histoire_maladie_manifestation, String histoire_maladie_autre,
			String allergieDescri, String diagnosticDescri, String autreDescri, Patient2 patient) {
		super();
		this.id = id;
		this.antecedents_chirugicaux_intervention = antecedents_chirugicaux_intervention;
		this.antecedents_chirugicaux_fracture = antecedents_chirugicaux_fracture;
		this.antecedents_chirugicaux_complications = antecedents_chirugicaux_complications;
		this.antecedents_chirugicaux_autre = antecedents_chirugicaux_autre;
		this.antecedents_medicaux_maladies = antecedents_medicaux_maladies;
		this.antecedents_medicaux_hospitalisation_passe = antecedents_medicaux_hospitalisation_passe;
		this.antecedents_medicaux_trouble_psychique = antecedents_medicaux_trouble_psychique;
		this.antecedents_medicaux_surchargeponderale = antecedents_medicaux_surchargeponderale;
		this.antecedents_medicaux_surveillancemedicale = antecedents_medicaux_surveillancemedicale;
		this.antecedents_medicaux_contextemaladie = antecedents_medicaux_contextemaladie;
		this.antecedents_medicaux_autre = antecedents_medicaux_autre;
		this.antecedents_femme = antecedents_femme;
		this.antecedents_allergiques_terrainatomique = antecedents_allergiques_terrainatomique;
		this.antecedents_allergiques_accidentsallergiquepasse = antecedents_allergiques_accidentsallergiquepasse;
		this.antecedents_familiaux = antecedents_familiaux;
		this.traitement_suivis_absorptionmedicament = traitement_suivis_absorptionmedicament;
		this.traitement_suivis_vaccinationajour = traitement_suivis_vaccinationajour;
		this.habitus_context_socioprofessionnel = habitus_context_socioprofessionnel;
		this.habitus_context_familial = habitus_context_familial;
		this.habitus_eventuelles_intoxications = habitus_eventuelles_intoxications;
		this.habitus_voyages_animaux_compagnie = habitus_voyages_animaux_compagnie;
		this.habitus_habitus_autre = habitus_habitus_autre;
		this.histoire_maladie_debut = histoire_maladie_debut;
		this.histoire_maladie_qualite = histoire_maladie_qualite;
		this.histoire_maladie_rythme = histoire_maladie_rythme;
		this.histoire_maladie_intensite = histoire_maladie_intensite;
		this.histoire_maladie_facteur = histoire_maladie_facteur;
		this.histoire_maladie_manifestation = histoire_maladie_manifestation;
		this.histoire_maladie_autre = histoire_maladie_autre;
		this.allergieDescri = allergieDescri;
		this.diagnosticDescri = diagnosticDescri;
		this.autreDescri = autreDescri;
		this.patient = patient;
	}



	public Long getId() {
		return id;
	}



	public void setId(Long id) {
		this.id = id;
	}



	public String getAntecedents_chirugicaux_intervention() {
		return antecedents_chirugicaux_intervention;
	}



	public void setAntecedents_chirugicaux_intervention(String antecedents_chirugicaux_intervention) {
		this.antecedents_chirugicaux_intervention = antecedents_chirugicaux_intervention;
	}



	public String getAntecedents_chirugicaux_fracture() {
		return antecedents_chirugicaux_fracture;
	}



	public void setAntecedents_chirugicaux_fracture(String antecedents_chirugicaux_fracture) {
		this.antecedents_chirugicaux_fracture = antecedents_chirugicaux_fracture;
	}



	public String getAntecedents_chirugicaux_complications() {
		return antecedents_chirugicaux_complications;
	}



	public void setAntecedents_chirugicaux_complications(String antecedents_chirugicaux_complications) {
		this.antecedents_chirugicaux_complications = antecedents_chirugicaux_complications;
	}



	public String getAntecedents_chirugicaux_autre() {
		return antecedents_chirugicaux_autre;
	}



	public void setAntecedents_chirugicaux_autre(String antecedents_chirugicaux_autre) {
		this.antecedents_chirugicaux_autre = antecedents_chirugicaux_autre;
	}



	public String getAntecedents_medicaux_maladies() {
		return antecedents_medicaux_maladies;
	}



	public void setAntecedents_medicaux_maladies(String antecedents_medicaux_maladies) {
		this.antecedents_medicaux_maladies = antecedents_medicaux_maladies;
	}



	public String getAntecedents_medicaux_hospitalisation_passe() {
		return antecedents_medicaux_hospitalisation_passe;
	}



	public void setAntecedents_medicaux_hospitalisation_passe(String antecedents_medicaux_hospitalisation_passe) {
		this.antecedents_medicaux_hospitalisation_passe = antecedents_medicaux_hospitalisation_passe;
	}



	public String getAntecedents_medicaux_trouble_psychique() {
		return antecedents_medicaux_trouble_psychique;
	}



	public void setAntecedents_medicaux_trouble_psychique(String antecedents_medicaux_trouble_psychique) {
		this.antecedents_medicaux_trouble_psychique = antecedents_medicaux_trouble_psychique;
	}



	public String getAntecedents_medicaux_surchargeponderale() {
		return antecedents_medicaux_surchargeponderale;
	}



	public void setAntecedents_medicaux_surchargeponderale(String antecedents_medicaux_surchargeponderale) {
		this.antecedents_medicaux_surchargeponderale = antecedents_medicaux_surchargeponderale;
	}



	public String getAntecedents_medicaux_surveillancemedicale() {
		return antecedents_medicaux_surveillancemedicale;
	}



	public void setAntecedents_medicaux_surveillancemedicale(String antecedents_medicaux_surveillancemedicale) {
		this.antecedents_medicaux_surveillancemedicale = antecedents_medicaux_surveillancemedicale;
	}



	public String getAntecedents_medicaux_contextemaladie() {
		return antecedents_medicaux_contextemaladie;
	}



	public void setAntecedents_medicaux_contextemaladie(String antecedents_medicaux_contextemaladie) {
		this.antecedents_medicaux_contextemaladie = antecedents_medicaux_contextemaladie;
	}



	public String getAntecedents_medicaux_autre() {
		return antecedents_medicaux_autre;
	}



	public void setAntecedents_medicaux_autre(String antecedents_medicaux_autre) {
		this.antecedents_medicaux_autre = antecedents_medicaux_autre;
	}



	public String getAntecedents_femme() {
		return antecedents_femme;
	}



	public void setAntecedents_femme(String antecedents_femme) {
		this.antecedents_femme = antecedents_femme;
	}



	public String getAntecedents_allergiques_terrainatomique() {
		return antecedents_allergiques_terrainatomique;
	}



	public void setAntecedents_allergiques_terrainatomique(String antecedents_allergiques_terrainatomique) {
		this.antecedents_allergiques_terrainatomique = antecedents_allergiques_terrainatomique;
	}



	public String getAntecedents_allergiques_accidentsallergiquepasse() {
		return antecedents_allergiques_accidentsallergiquepasse;
	}



	public void setAntecedents_allergiques_accidentsallergiquepasse(
			String antecedents_allergiques_accidentsallergiquepasse) {
		this.antecedents_allergiques_accidentsallergiquepasse = antecedents_allergiques_accidentsallergiquepasse;
	}



	public String getAntecedents_familiaux() {
		return antecedents_familiaux;
	}



	public void setAntecedents_familiaux(String antecedents_familiaux) {
		this.antecedents_familiaux = antecedents_familiaux;
	}



	public String getTraitement_suivis_absorptionmedicament() {
		return traitement_suivis_absorptionmedicament;
	}



	public void setTraitement_suivis_absorptionmedicament(String traitement_suivis_absorptionmedicament) {
		this.traitement_suivis_absorptionmedicament = traitement_suivis_absorptionmedicament;
	}



	public String getTraitement_suivis_vaccinationajour() {
		return traitement_suivis_vaccinationajour;
	}



	public void setTraitement_suivis_vaccinationajour(String traitement_suivis_vaccinationajour) {
		this.traitement_suivis_vaccinationajour = traitement_suivis_vaccinationajour;
	}



	public String getHabitus_context_socioprofessionnel() {
		return habitus_context_socioprofessionnel;
	}



	public void setHabitus_context_socioprofessionnel(String habitus_context_socioprofessionnel) {
		this.habitus_context_socioprofessionnel = habitus_context_socioprofessionnel;
	}



	public String getHabitus_context_familial() {
		return habitus_context_familial;
	}



	public void setHabitus_context_familial(String habitus_context_familial) {
		this.habitus_context_familial = habitus_context_familial;
	}



	public String getHabitus_eventuelles_intoxications() {
		return habitus_eventuelles_intoxications;
	}



	public void setHabitus_eventuelles_intoxications(String habitus_eventuelles_intoxications) {
		this.habitus_eventuelles_intoxications = habitus_eventuelles_intoxications;
	}



	public String getHabitus_voyages_animaux_compagnie() {
		return habitus_voyages_animaux_compagnie;
	}



	public void setHabitus_voyages_animaux_compagnie(String habitus_voyages_animaux_compagnie) {
		this.habitus_voyages_animaux_compagnie = habitus_voyages_animaux_compagnie;
	}



	public String getHabitus_habitus_autre() {
		return habitus_habitus_autre;
	}



	public void setHabitus_habitus_autre(String habitus_habitus_autre) {
		this.habitus_habitus_autre = habitus_habitus_autre;
	}



	public String getHistoire_maladie_debut() {
		return histoire_maladie_debut;
	}



	public void setHistoire_maladie_debut(String histoire_maladie_debut) {
		this.histoire_maladie_debut = histoire_maladie_debut;
	}



	public String getHistoire_maladie_qualite() {
		return histoire_maladie_qualite;
	}



	public void setHistoire_maladie_qualite(String histoire_maladie_qualite) {
		this.histoire_maladie_qualite = histoire_maladie_qualite;
	}



	public String getHistoire_maladie_rythme() {
		return histoire_maladie_rythme;
	}



	public void setHistoire_maladie_rythme(String histoire_maladie_rythme) {
		this.histoire_maladie_rythme = histoire_maladie_rythme;
	}



	public String getHistoire_maladie_intensite() {
		return histoire_maladie_intensite;
	}



	public void setHistoire_maladie_intensite(String histoire_maladie_intensite) {
		this.histoire_maladie_intensite = histoire_maladie_intensite;
	}



	public String getHistoire_maladie_facteur() {
		return histoire_maladie_facteur;
	}



	public void setHistoire_maladie_facteur(String histoire_maladie_facteur) {
		this.histoire_maladie_facteur = histoire_maladie_facteur;
	}



	public String getHistoire_maladie_manifestation() {
		return histoire_maladie_manifestation;
	}



	public void setHistoire_maladie_manifestation(String histoire_maladie_manifestation) {
		this.histoire_maladie_manifestation = histoire_maladie_manifestation;
	}



	public String getHistoire_maladie_autre() {
		return histoire_maladie_autre;
	}



	public void setHistoire_maladie_autre(String histoire_maladie_autre) {
		this.histoire_maladie_autre = histoire_maladie_autre;
	}



	public String getAllergieDescri() {
		return allergieDescri;
	}



	public void setAllergieDescri(String allergieDescri) {
		this.allergieDescri = allergieDescri;
	}



	public String getDiagnosticDescri() {
		return diagnosticDescri;
	}



	public void setDiagnosticDescri(String diagnosticDescri) {
		this.diagnosticDescri = diagnosticDescri;
	}



	public String getAutreDescri() {
		return autreDescri;
	}



	public void setAutreDescri(String autreDescri) {
		this.autreDescri = autreDescri;
	}



	public Patient2 getPatient() {
		return patient;
	}



	public void setPatient(Patient2 patient) {
		this.patient = patient;
	}
	
	
	
	
	
	
	
	

    
    

	


     
	




	

	
}
