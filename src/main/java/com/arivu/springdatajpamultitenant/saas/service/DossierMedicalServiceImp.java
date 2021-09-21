package com.arivu.springdatajpamultitenant.saas.service;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.arivu.springdatajpamultitenant.saas.model.consultation_synthese;
import com.arivu.springdatajpamultitenant.saas.model.consultation_synthese_result;
import com.arivu.springdatajpamultitenant.saas.model.dossier_medical;
import com.arivu.springdatajpamultitenant.saas.repository.ConsultJpaRepository;
import com.arivu.springdatajpamultitenant.saas.repository.DossierMedicalJpaRepository;
import com.arivu.springdatajpamultitenant.saas.repository.PatientRepository;
import com.arivu.springdatajpamultitenant.saas.web.dto.ConsultationSyntheseDto;
import com.arivu.springdatajpamultitenant.saas.web.dto.DossierMedicalDto;



@Service
public class DossierMedicalServiceImp implements DossierMedicalService{

    @Autowired
    private ConsultJpaRepository consultJpaRepository;

	@Autowired
    private DossierMedicalJpaRepository dossierjpaRepository;
	
	@Autowired
    private PatientRepository patientRepository;
	
	
	public List<dossier_medical> DossierMedicalfindALL()
	{
		return dossierjpaRepository.findAll();
	}
	
	public List<consultation_synthese> findsyntheseByIdPatient(long idpatient )
	{
		return consultJpaRepository.findsyntheseByIdPatient(idpatient);
	}
	
	
	public dossier_medical finddossierByIdPatient(long idpatient )
	{
		return dossierjpaRepository.finddossierByIdPatient(idpatient);
	}
	
	public dossier_medical DossierMedicalfindbyid(long id )
	{
		
		long id2 = 1 ;
		dossier_medical result=null;
		// DossierMedical  dosme  = dossierjpaRepository.finddossierById(id2);
		System.out.print(" BBBBB");
		/*
		 * for ( DossierMedical i : dosme) {
		 * 
		 * 
		 * System.out.print(i.getId() + "oooooo "+i.getAllergieDescri()); if(i.getId()
		 * == id) {System.out.print(i.getId() + " true"+i.getAllergieDescri()); result =
		 * i ;
		 * 
		 * } }
		 */
		       
		//  System.out.print(" CCCCC"+dosme.getAllergieDescri());
		  
	          
		  return result;
	
		
	}
	
	public void DossierMedicaleAddSynthese(DossierMedicalDto dossierDto) throws IOException
	{
		
		  
		dossier_medical medicaladd = new dossier_medical();
		    medicaladd.setId(patientRepository.findpatientById(dossierDto.getPatientDossier()).getIdonglet());
		  System.out.print("okey date A: "+dossierDto.getAntecedents_femme());
		  
		  
			medicaladd.setPatient(patientRepository.findpatientById(dossierDto.getPatientDossier()));
		 // medicaladd.setPatientDossier(patientRepository.findpatientById(dossierDto.
		  //getPatientDossier()));
		  
		  medicaladd.setAntecedents_allergiques_accidentsallergiquepasse(dossierDto.getAntecedents_allergiques_accidentsallergiquepasse());
		  
		  medicaladd.setAntecedents_allergiques_terrainatomique(dossierDto.getAntecedents_allergiques_terrainatomique());
		  
		  medicaladd.setAntecedents_chirugicaux_autre(dossierDto.getAntecedents_chirugicaux_autre());
		  
		  medicaladd.setAntecedents_chirugicaux_complications(dossierDto.getAntecedents_chirugicaux_complications());
		  
		  medicaladd.setAntecedents_chirugicaux_fracture(dossierDto.getAntecedents_chirugicaux_fracture());
		  
		  medicaladd.setAntecedents_chirugicaux_intervention(dossierDto.getAntecedents_chirugicaux_intervention());
		  
		  medicaladd.setAntecedents_familiaux(dossierDto.getAntecedents_familiaux());
		  
		  medicaladd.setAntecedents_femme(dossierDto.getAntecedents_femme());
		  
		  medicaladd.setAntecedents_medicaux_autre(dossierDto.getAntecedents_medicaux_autre());
		  
		  medicaladd.setAntecedents_medicaux_contextemaladie(dossierDto.getAntecedents_medicaux_contextemaladie());
		  
		  medicaladd.setAntecedents_medicaux_hospitalisation_passe(dossierDto.getAntecedents_medicaux_hospitalisation_passe());
		  
		  medicaladd.setAntecedents_medicaux_maladies(dossierDto.getAntecedents_medicaux_maladies());
		  
		  medicaladd.setAntecedents_medicaux_surchargeponderale(dossierDto.getAntecedents_medicaux_surchargeponderale());
		  
		  medicaladd.setAntecedents_medicaux_surveillancemedicale(dossierDto.getAntecedents_medicaux_surveillancemedicale());
		  
		  medicaladd.setAntecedents_medicaux_trouble_psychique(dossierDto.getAntecedents_medicaux_trouble_psychique());
		  
		  
		  
		  medicaladd.setAutreDescri(dossierDto.getAutreDescri());
		  
		  medicaladd.setDiagnosticDescri(dossierDto.getDiagnosticDescri());
		  
		  medicaladd.setHabitus_context_familial(dossierDto.getHabitus_context_familial());
		  
		  medicaladd.setHabitus_context_socioprofessionnel(dossierDto.getHabitus_context_socioprofessionnel());
		  
		  medicaladd.setHabitus_eventuelles_intoxications(dossierDto.getHabitus_eventuelles_intoxications());
		  
		  medicaladd.setHabitus_habitus_autre(dossierDto.getHabitus_habitus_autre());
		  
		  medicaladd.setHabitus_voyages_animaux_compagnie(dossierDto.getHabitus_voyages_animaux_compagnie());
		  
		  medicaladd.setHistoire_maladie_autre(dossierDto.getHistoire_maladie_autre());
		  
		  medicaladd.setHistoire_maladie_debut(dossierDto.getHistoire_maladie_debut());
		  
		  medicaladd.setHistoire_maladie_facteur(dossierDto.getHistoire_maladie_facteur());
		  
		  medicaladd.setHistoire_maladie_intensite(dossierDto.getHistoire_maladie_intensite());
		  
		  medicaladd.setHistoire_maladie_manifestation(dossierDto.getHistoire_maladie_manifestation());
		  
		  medicaladd.setHistoire_maladie_qualite(dossierDto.getHistoire_maladie_qualite());
		  
		  medicaladd.setHistoire_maladie_rythme(dossierDto.getHistoire_maladie_rythme());
		  
		  medicaladd.setHistoire_maladie_autre(dossierDto.getHistoire_maladie_autre());
		  
		  medicaladd.setTraitement_suivis_absorptionmedicament(dossierDto.getTraitement_suivis_absorptionmedicament());
		  
		  medicaladd.setTraitement_suivis_vaccinationajour(dossierDto.getTraitement_suivis_vaccinationajour());
		  
		
		  
		  medicaladd.setAllergieDescri(dossierDto.getAllergieDescri());
		  
		  
		  dossierjpaRepository.save(medicaladd); 
		  
	}
	
	public void DossierMedicaleAdd(DossierMedicalDto dossierDto)
	{
		
		/*  à ajouter
		 * dossier_medical medicaladd = new dossier_medical();
		 * 
		 * System.out.print("okey date : "+dossierDto.getPatientDossier());
		 * medicaladd.setPatient(patientRepository.findpatientById(dossierDto.
		 * getPatientDossier())); //medicaladd.se(dossierDto.getAllergieDescri());
		 * medicaladd.setAntecendents_descri(dossierDto.getAntecendentsDescri());
		 * medicaladd.setAutre_descri(dossierDto.getAutreDescri());
		 * 
		 * medicaladd.setAllergie_descri(dossierDto.getAllergieDescri());
		 * medicaladd.setDiagnostic_descri(dossierDto.getDiagnosticDescri());
		 * medicaladd.setTraitementDescri(dossierDto.getTraitementDescri());
		 * 
		 * 
		 * medicaladd.setId(patientRepository.findpatientById(dossierDto.
		 * getPatientDossier()).getIdonglet());
		 * 
		 * dossierjpaRepository.saveAndFlush(medicaladd);
		 */
		try {
			
		

		  dossier_medical medicaladd = new dossier_medical();
		    medicaladd.setId(patientRepository.findpatientById(dossierDto.getPatientDossier()).getIdonglet());
		  System.out.print("okey date A: "+dossierDto.getAntecedents_femme());
		  
		  
			medicaladd.setPatient(patientRepository.findpatientById(dossierDto.getPatientDossier()));
		 // medicaladd.setPatientDossier(patientRepository.findpatientById(dossierDto.
		  //getPatientDossier()));
		  
		  medicaladd.setAntecedents_allergiques_accidentsallergiquepasse(dossierDto.getAntecedents_allergiques_accidentsallergiquepasse());
		  
		  medicaladd.setAntecedents_allergiques_terrainatomique(dossierDto.getAntecedents_allergiques_terrainatomique());
		  
		  medicaladd.setAntecedents_chirugicaux_autre(dossierDto.getAntecedents_chirugicaux_autre());
		  
		  medicaladd.setAntecedents_chirugicaux_complications(dossierDto.getAntecedents_chirugicaux_complications());
		  
		  medicaladd.setAntecedents_chirugicaux_fracture(dossierDto.getAntecedents_chirugicaux_fracture());
		  
		  medicaladd.setAntecedents_chirugicaux_intervention(dossierDto.getAntecedents_chirugicaux_intervention());
		  
		  medicaladd.setAntecedents_familiaux(dossierDto.getAntecedents_familiaux());
		  
		  medicaladd.setAntecedents_femme(dossierDto.getAntecedents_femme());
		  
		  medicaladd.setAntecedents_medicaux_autre(dossierDto.getAntecedents_medicaux_autre());
		  
		  medicaladd.setAntecedents_medicaux_contextemaladie(dossierDto.getAntecedents_medicaux_contextemaladie());
		  
		  medicaladd.setAntecedents_medicaux_hospitalisation_passe(dossierDto.getAntecedents_medicaux_hospitalisation_passe());
		  
		  medicaladd.setAntecedents_medicaux_maladies(dossierDto.getAntecedents_medicaux_maladies());
		  
		  medicaladd.setAntecedents_medicaux_surchargeponderale(dossierDto.getAntecedents_medicaux_surchargeponderale());
		  
		  medicaladd.setAntecedents_medicaux_surveillancemedicale(dossierDto.getAntecedents_medicaux_surveillancemedicale());
		  
		  medicaladd.setAntecedents_medicaux_trouble_psychique(dossierDto.getAntecedents_medicaux_trouble_psychique());
		  
		  
		  
		  medicaladd.setAutreDescri(dossierDto.getAutreDescri());
		  
		  medicaladd.setDiagnosticDescri(dossierDto.getDiagnosticDescri());
		  
		  medicaladd.setHabitus_context_familial(dossierDto.getHabitus_context_familial());
		  
		  medicaladd.setHabitus_context_socioprofessionnel(dossierDto.getHabitus_context_socioprofessionnel());
		  
		  medicaladd.setHabitus_eventuelles_intoxications(dossierDto.getHabitus_eventuelles_intoxications());
		  
		  medicaladd.setHabitus_habitus_autre(dossierDto.getHabitus_habitus_autre());
		  
		  medicaladd.setHabitus_voyages_animaux_compagnie(dossierDto.getHabitus_voyages_animaux_compagnie());
		  
		  medicaladd.setHistoire_maladie_autre(dossierDto.getHistoire_maladie_autre());
		  
		  medicaladd.setHistoire_maladie_debut(dossierDto.getHistoire_maladie_debut());
		  
		  medicaladd.setHistoire_maladie_facteur(dossierDto.getHistoire_maladie_facteur());
		  
		  medicaladd.setHistoire_maladie_intensite(dossierDto.getHistoire_maladie_intensite());
		  
		  medicaladd.setHistoire_maladie_manifestation(dossierDto.getHistoire_maladie_manifestation());
		  
		  medicaladd.setHistoire_maladie_qualite(dossierDto.getHistoire_maladie_qualite());
		  
		  medicaladd.setHistoire_maladie_rythme(dossierDto.getHistoire_maladie_rythme());
		  
		  medicaladd.setHistoire_maladie_autre(dossierDto.getHistoire_maladie_autre());
		  
		  medicaladd.setTraitement_suivis_absorptionmedicament(dossierDto.getTraitement_suivis_absorptionmedicament());
		  
		  medicaladd.setTraitement_suivis_vaccinationajour(dossierDto.getTraitement_suivis_vaccinationajour());
		  
		
		  
		  medicaladd.setAllergieDescri(dossierDto.getAllergieDescri());
			System.out.println(" add dossier save "+medicaladd.getAntecedents_femme());;
		  dossierjpaRepository.save(medicaladd);
	}catch(Exception e) {
		 System.out.print("erreur insp"+e);
		}  
	}
	

	}

